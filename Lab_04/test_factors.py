import pytest
from FlaskHttpExample import app
from factoring import factors_of

@pytest.fixture
def client():
    return app.test_client()

# Factoring logic
def test_composite_12():
    assert factors_of(12) == [1, 2, 2, 3]

def test_prime_returns_itself():
    assert factors_of(7) == [7]

def test_two_is_prime():
    assert factors_of(2) == [2]

def test_one():
    assert factors_of(1) == [1]

def test_360():
    assert factors_of(360) == [1, 2, 2, 2, 3, 3, 5]

def test_zero_and_negative_raise():
    with pytest.raises(ValueError):
        factors_of(0)
    with pytest.raises(ValueError):
        factors_of(-5)


# HTTP endpoint
def test_root(client):
    assert client.get('/').status_code == 200

def test_endpoint_composite(client):
    r = client.post('/factors', json={'inINT': 12})
    assert r.status_code == 200
    assert r.get_json() == {'inINT': 12, 'factors': [1, 2, 2, 3]}

def test_endpoint_prime(client):
    r = client.post('/factors', json={'inINT': 13})
    assert r.get_json()['factors'] == [13]

def test_endpoint_missing_field(client):
    assert client.post('/factors', json={'x': 5}).status_code == 400

def test_endpoint_not_an_integer(client):
    assert client.post('/factors', json={'inINT': 'abc'}).status_code == 400

def test_endpoint_zero_and_negative(client):
    assert client.post('/factors', json={'inINT': 0}).status_code == 400
    assert client.post('/factors', json={'inINT': -4}).status_code == 400

def test_endpoint_no_json_body(client):
    assert client.post('/factors').status_code == 400