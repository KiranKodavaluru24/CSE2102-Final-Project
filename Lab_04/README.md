# Lab 4 Flask Factoring Service

A Python and Flask backend service that exposes a 'POST /factors' endpoint to return the factor of a positive integer, paired with 'pytest' unit and endpoints tests

## Requrements
 Python 3.12 with 'venv'
 Dependencies in 'requriments.txt' ('flask','pytest','httpx')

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
python FlaskHttpExample.py
```

The server listens on `http://127.0.0.1:5000` with routes `/`, `/greeting`, `/submit`, and `/factors`.

## Call the Factoring Endpoint

PowerShell (in a second terminal while the server is running):

```powershell
Invoke-RestMethod -Method Post -Uri [http://127.0.0.1:5000/factors](http://127.0.0.1:5000/factors) -ContentType "application/json" -Body '{"inINT": 12}'
```

Linux/Mac:

```bash
curl -X POST -H "Content-Type: application/json" -d '{"inINT": 12}' [http://127.0.0.1:5000/factors](http://127.0.0.1:5000/factors)
```

Returns `{"inINT": 12, "factors": [1, 2, 2, 3]}` for `12`. A prime like `13` returns `[13]`. Invalid input (missing field, non-integer, zero, negative, or missing JSON body) returns HTTP `400`.

## Run the Tests

```bash
python -m pytest -v
```

Expected result: `13 passed`.

## Architecture

mermaid
flowchart LR
    C["<b>Client / Test Client</b><br/>POST /factors JSON"] --> F["<b>FlaskHttpExample.py</b><br/>Validates input & returns JSON/400"]
    F --> P["<b>factoring.py</b><br/>trial_division() & factors_of()"]
    T["<b>test_factors.py</b><br/>13 pytest unit & route tests"] -.-> F
    T -.-> P

### Design & Notes

-Separation of Concerns: HTTP routing and request validation live in `FlaskHttpExample.py`, while prime/composite factoring lives in `factoring.py` (rejecting booleans and non-positive integers with `400` or `ValueError`).
-Testing: `test_factors.py` uses Flask's `test_client()` fixture to verify both pure factoring edge cases and HTTP status/JSON responses.

See `DESCRIPTION.md` for migration notes and AI usage disclosure.