# Lab 8: React Quiz with Scoring

## What I did
- Found a bug in the starter quiz: the score and count went up on every
  click, so changing an answer inflated the score (for example 3/5 on a
  3-question quiz).
- Refactored the scoring into a controller (src/controller/ScoreController.js).
  The controller stores one answer per question and works out the score from
  those answers, so picking again replaces the earlier pick.
- Extended the model (src/model/MyState.js): added per-question answers,
  count setter/getter and reset, and fixed zeroScore(), which was missing
  "this." and would crash.
- Added a second page, Results (src/components/Results.js), with the score,
  a message, a review of each answer, and Back/Retake buttons.
- Restyled both pages (src/App.css).
- Wrote tests: unit tests for the model and the controller, and functional
  tests that click through the whole quiz (27 tests in 4 suites).