# LAB 5
For this lab I built a publish-subscribe server with Flask. I started from the flaskPubSub
starter code, which already had endpoints to add, list and delete subscribers.
The server keeps all the subscribers in a dictionary (name -> URL). There are four endpoints:
- add a subscriber (name and URL)
- list all subscribers
- delete a subscriber by name
- update the subject, which prints a message for each subscriber

For the notifications I just used print statements on the server, which the lab allows.
I changed a few things in the starter code. The update endpoint had a bug: it saved the new
subject in a local variable, so the server never actually remembered it. Adding `global subject`
fixed that. I also made the endpoints return a 400 error if something is missing from the request,
instead of crashing.
I wrote 13 tests with pytest. They check adding, listing, deleting, deleting someone who isn't
there (404), notifying everyone, and making sure a deleted subscriber doesn't get notified.
They all pass.
In the video I run the tests, then start the server in one terminal and use a second terminal
to add subscribers, list them, delete one, and send an update.
I used Claude (Anthropic) to help set up the project and write the tests.