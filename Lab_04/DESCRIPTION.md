# Lab 4 Description

I started from the Flask example in `week05/http` and added a backend endpoint,
`POST /factors`. It receives JSON `{"inINT": n}` and returns the factors of n as a list.
For a prime it returns `[n]`; otherwise it returns 1 followed by the prime factors,
so 12 returns `[1, 2, 2, 3]`.

The factoring logic is in `factoring.py`. It uses the trial-division function from the lab
handout, which was AI-generated, plus a small wrapper that applies the lab's prime/non-prime rule.
Claude (Anthropic) also helped me structure the project and write the tests.

The endpoint returns HTTP 400 for a missing field, a non-integer, zero or a negative number.

I wrote 13 pytest tests: factoring logic (composite, prime, 1, 2, 360, invalid input) and
the HTTP endpoint using Flask's test client. All 13 pass. The video shows the tests
running and the server answering requests.