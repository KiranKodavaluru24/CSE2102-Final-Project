import React from 'react';
import my_state from './my_state';
import ScoreController from '../controller/ScoreController';
import my_questions from '../model/basic_questions.json';

function Results({ onBack, onRetake }) {
    const controller = new ScoreController(my_questions, my_state);
    const percent = controller.getPercent();

    const retake = () => {
        controller.reset();
        onRetake();
    };

    return (
        <div className="card">
            <h1 className="title">Results</h1>

            <h2 className="score-line">
                {controller.getScore()} / {controller.getTotal()} ({percent}%)
            </h2>
            <div className="bar">
                <div
                    className={"bar-fill " + (percent >= 60 ? "good" : "bad")}
                    style={{ width: percent + '%' }}
                />
            </div>
            <p className="feedback">{controller.getFeedback()}</p>

            {my_questions.map((quest) => {
                const picked = controller.getSelected(quest["id"]);
                const correct = quest["answers"].find((a) => a["isCorrect"])["answer"];
                const isRight = picked === correct;
                return (
                    <div
                        className={"review-item " + (isRight ? "good" : "bad")}
                        key={quest["id"]}
                    >
                        <h3>
                            <span className="mark">{isRight ? '✓' : '✗'}</span> {quest["question"]}
                        </h3>
                        <p>Your answer: {picked === null ? 'Not answered' : picked}</p>
                        <p>Correct answer: {correct}</p>
                    </div>
                );
            })}

            <div className="actions">
                <button className="btn btn-secondary" onClick={onBack}>Back to quiz</button>
                <button className="btn btn-primary" onClick={retake}>Retake quiz</button>
            </div>
        </div>
    );
}

export default Results;