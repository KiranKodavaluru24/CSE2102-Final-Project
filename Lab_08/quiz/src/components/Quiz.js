import React from 'react';

import my_state from './my_state';
import ScoreController from '../controller/ScoreController';

import my_questions from '../model/basic_questions.json';


class Quiz extends React.Component {

    controller = new ScoreController(my_questions, my_state);

    state = {
        score: this.controller.getScore(),
        count: this.controller.getCount()
    };

    pick = (questionId, answerText) => {
        this.controller.selectAnswer(questionId, answerText);
        this.setState({
            score: this.controller.getScore(),
            count: this.controller.getCount()
        });
    };

    handleSubmit = () => {
        alert("Total score: " + this.controller.getScore() + "/" + this.controller.getTotal());
        if (this.props.onFinish) {
            this.props.onFinish();
        }
    };

    render() {
        const total = this.controller.getTotal();
        const answered = this.controller.getCount();
        const progress = total === 0 ? 0 : Math.round((answered / total) * 100);

        return (
            <div className="card">
                <h1 className="title">My Questions</h1>

                <div className="progress">
                    <div className="progress-fill" style={{ width: progress + '%' }} />
                </div>
                <p className="progress-text">{answered} of {total} answered</p>

                {my_questions.map((quest) => (
                    <div className="question" key={quest["id"]}>
                        <h2>{quest["question"]}</h2>
                        {quest["answers"].map((ans) => {
                            const selected = this.controller.getSelected(quest["id"]) === ans["answer"];
                            return (
                                <label
                                    className={"option" + (selected ? " selected" : "")}
                                    key={ans["answer"]}
                                >
                                    <input
                                        type="radio"
                                        name={quest["id"]}
                                        checked={selected}
                                        onChange={() => this.pick(quest["id"], ans["answer"])}
                                    />
                                    <span>{ans["answer"]}</span>
                                </label>
                            );
                        })}
                    </div>
                ))}

                <div className="actions">
                    <button className="btn btn-primary" onClick={this.handleSubmit}>Done</button>
                </div>
            </div>
        );
    }
}

export default Quiz;