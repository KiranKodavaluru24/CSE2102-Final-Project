from flask import Flask, request, jsonify
from factoring import factors_of

app = Flask(__name__)


@app.route('/', methods=['GET'])
def root():
    return jsonify({'main endpoint': 'Ack'})


@app.route('/greeting', methods=['GET'])
def greeting():
    data = request.json
    name = data.get('name')
    return jsonify({'message': f'Hello {name}'})


@app.route('/submit', methods=['POST'])
def submit():
    data = request.json
    name = data.get('name')
    address = data.get('address')
    return jsonify({'message': f'You sent name: {name} and address: {address}'})


@app.route('/factors', methods=['POST'])
def factors():
    data = request.get_json(silent=True)
    if not isinstance(data, dict) or 'inINT' not in data:
        return jsonify({'error': 'Send JSON like {"inINT": 12}'}), 400

    in_int = data['inINT']
    if isinstance(in_int, bool) or not isinstance(in_int, int) or in_int < 1:
        return jsonify({'error': 'inINT must be a positive integer'}), 400

    return jsonify({'inINT': in_int, 'factors': factors_of(in_int)})


if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)