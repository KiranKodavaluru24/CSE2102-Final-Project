import pytest
import FlaskPubSub
from FlaskPubSub import app, subscribers

GRACE = {'name': 'Grace', 'URI': 'http://grace.example.com'}
ADA = {'name': 'Ada', 'URI': 'http://ada.example.com'}
ALAN = {'name': 'Alan', 'URI': 'http://example.com'}


@pytest.fixture
def client():
    subscribers.clear()          # each test starts with no subscribers
    FlaskPubSub.subject = ""
    return app.test_client()


def test_home(client):
    r = client.get('/')
    assert r.status_code == 200
    assert b'Hello from Flask!' in r.data

def test_add_subscriber(client):
    r = client.post('/add-subscriber', json=GRACE)
    assert r.status_code == 200
    assert client.get('/list-subscribers').get_json() == \
        {'subscribers': {'Grace': 'http://grace.example.com'}}

def test_add_subscriber_missing_fields(client):
    assert client.post('/add-subscriber', json={'name': 'Grace'}).status_code == 400
    assert client.post('/add-subscriber', json={'URI': 'http://x.com'}).status_code == 400

def test_add_three_and_list(client):
    for s in (GRACE, ADA, ALAN):
        client.post('/add-subscriber', json=s)
    assert client.get('/list-subscribers').get_json()['subscribers'] == {
        'Grace': 'http://grace.example.com',
        'Ada': 'http://ada.example.com',
        'Alan': 'http://example.com',
    }

def test_add_same_name_overwrites_url(client):
    client.post('/add-subscriber', json=GRACE)
    client.post('/add-subscriber', json={'name': 'Grace', 'URI': 'http://new.example.com'})
    assert client.get('/list-subscribers').get_json()['subscribers'] == \
        {'Grace': 'http://new.example.com'}

def test_delete_subscriber(client):
    client.post('/add-subscriber', json=GRACE)
    r = client.delete('/delete-subscriber', json={'name': 'Grace'})
    assert r.status_code == 200
    assert client.get('/list-subscribers').get_json()['subscribers'] == {}

def test_delete_unknown_subscriber_returns_404(client):
    r = client.delete('/delete-subscriber', json={'name': 'Bob'})
    assert r.status_code == 404

def test_delete_missing_name_returns_400(client):
    assert client.delete('/delete-subscriber', json={}).status_code == 400

def test_update_notifies_each_subscriber(client, capsys):
    client.post('/add-subscriber', json=GRACE)
    client.post('/add-subscriber', json=ADA)
    capsys.readouterr()          # discard earlier prints
    r = client.post('/update-and-notify', json={'subject-update': 'buy IBM'})
    out = capsys.readouterr().out
    assert r.status_code == 200
    assert 'Notifying Grace at http://grace.example.com of the new subject: buy IBM' in out
    assert 'Notifying Ada at http://ada.example.com of the new subject: buy IBM' in out

def test_update_stores_subject(client):
    client.post('/update-and-notify', json={'subject-update': 'buy IBM'})
    assert FlaskPubSub.subject == 'buy IBM'

def test_update_with_no_subscribers(client):
    r = client.post('/update-and-notify', json={'subject-update': 'buy IBM'})
    assert r.status_code == 200
    assert r.get_json()['notified'] == []

def test_deleted_subscriber_not_notified(client, capsys):
    client.post('/add-subscriber', json=GRACE)
    client.post('/add-subscriber', json=ADA)
    client.delete('/delete-subscriber', json={'name': 'Grace'})
    capsys.readouterr()
    client.post('/update-and-notify', json={'subject-update': 'sell IBM'})
    out = capsys.readouterr().out
    assert 'Notifying Ada' in out
    assert 'Notifying Grace' not in out

def test_update_missing_subject_returns_400(client):
    assert client.post('/update-and-notify', json={}).status_code == 400
    assert client.post('/update-and-notify', json={'x': 1}).status_code == 400