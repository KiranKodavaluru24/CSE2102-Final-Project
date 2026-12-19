# CSE 2102 - Lab 5: Flask Publish/Subscribe Service

A Python & Flask publish-subscribe server that stores subscribers (`name -> URI`) in memory and exposes endpoints to add, list, delete, and notify subscribers when the subject changes.

## Requirements

- Python 3.x with `venv`
- Dependencies in `requirements.txt` (`flask`, `pytest`)

## Setup

Windows (PowerShell):

```powershell
python -m venv .venv
.venv\Scripts\Activate.ps1
pip install -r requirements.txt
```

Linux/Mac:

```bash
python -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```

## Run the Server

```bash
python FlaskPubSub.py
```

The server listens on `http://127.0.0.1:5000` with endpoints:

- `GET /` - health check (`Hello from Flask!`)
- `POST /add-subscriber` - add or overwrite a subscriber (`{"name": "...", "URI": "..."}`)
- `GET /list-subscribers` - return current `subscribers` dictionary
- `DELETE /delete-subscriber` - remove a subscriber by `name` (`404` if missing, `400` if invalid)
- `POST /update-and-notify`- update `subject` (`{"subject-update": "..."}`) and log notifications

## Run the Tests

```bash
python -m pytest -v
```

Expected result: `13 passed`.

## Architecture

```mermaid
flowchart LR
    C["<b>Client / Test Client</b><br/>JSON requests"] --> F["<b>FlaskPubSub.py</b><br/>Routes & validation<br/>(400 / 404 / 200)"]
    F --> S[("<b>In-Memory State</b><br/>subscribers dict<br/>global subject")]
    F --> N["<b>Notifications</b><br/>Server console print<br/>+ notified list"]
    T["<b>test_pubsub.py</b><br/>13 pytest tests<br/>(capsys + test_client)"] -.-> F
```

### Design & Notes

-Publish/Subscribe Pattern: `FlaskPubSub.py` decouples publishers (`POST /update-and-notify`) from subscribers (`subscribers` map) and returns the `notified` list alongside server log output.
-Bug Fixes & Validation: Fixed the starter code's local-variable scoping bug by using `global subject`, and added `get_json_dict()` guardrails so malformed or missing fields return `400` instead of crashing.

See `DESCRIPTION.md` for full lab notes and AI usage disclosure[cite: 25, 26, 27, 28, 29].