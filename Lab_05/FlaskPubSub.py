from flask import Flask, request, jsonify

app = Flask(__name__)

# All subscribers live on the publisher server: name -> URI
subscribers = {}
subject = ""


def get_json_dict():
    """Return the JSON body as a dict, or {} if it is missing or malformed."""
    data = request.get_json(silent=True)
    return data if isinstance(data, dict) else {}


@app.route('/')
def home():
    return "Hello from Flask!"


@app.route('/add-subscriber', methods=['POST'])
def add_subscriber():
    data = get_json_dict()
    name = data.get('name')
    uri = data.get('URI')
    if not name or not uri:
        return jsonify({'message': 'Send JSON with "name" and "URI"'}), 400
    subscribers[name] = uri
    print(f"You entered: Name={name}, Address={uri}")
    return jsonify({'message': f'You sent name: {name} and address: {uri}'})


@app.route('/list-subscribers', methods=['GET'])
def list_subscribers():
    return jsonify({'subscribers': subscribers})


@app.route('/delete-subscriber', methods=['DELETE'])
def delete_subscriber():
    name = get_json_dict().get('name')
    if not name:
        return jsonify({'message': 'Send JSON with "name"'}), 400
    if name in subscribers:
        del subscribers[name]
        print(f"Delete Subscriber: {name}")
        return jsonify({'message': f'Successfully deleted subscriber: {name}'})
    print(f"Subscriber not found: {name}")
    return jsonify({'message': f'Subscriber not found: {name}'}), 404


@app.route('/update-and-notify', methods=['POST'])
def update_and_notify():
    global subject  # fix: without this, the stored subject was never updated
    new_subject = get_json_dict().get('subject-update')
    if not new_subject:
        return jsonify({'message': 'Send JSON with "subject-update"'}), 400
    subject = new_subject
    print(f"You updated the subject to: {subject}")
    notified = []
    for name, uri in subscribers.items():
        print(f"Notifying {name} at {uri} of the new subject: {subject}")
        notified.append(name)
    return jsonify({'message': f'You updated subject to: {subject}',
                    'notified': notified})


if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)