import MyState from '../model/MyState';

class ScoreController {

    constructor(questions, state = new MyState()) {
        this.questions = questions;
        this.state = state;
    }

    selectAnswer(questionId, answerText) {
        const question = this.questions.find(q => q.id === questionId);
        const choice = question.answers.find(a => a.answer === answerText);

        this.state.answers[questionId] = {
            answer: choice.answer,
            isCorrect: choice.isCorrect
        };

        this.recalculate();
    }

    recalculate() {
        const picked = Object.values(this.state.answers);

        this.state.setScore(picked.filter(p => p.isCorrect).length);
        this.state.setCount(picked.length);
    }

    getSelected(questionId) {
        const picked = this.state.answers[questionId];
        return picked ? picked.answer : null;
    }

    getScore() { return this.state.getScore(); }
    getCount() { return this.state.getCount(); }
    getTotal() { return this.questions.length; }

    getPercent() {
        if (this.questions.length === 0) return 0;
        return Math.round((this.getScore() / this.getTotal()) * 100);
    }

    getFeedback() {
        const percent = this.getPercent();
        if (percent === 100) return 'Perfect!';
        if (percent >= 60) return 'Great job!';
        if (percent >= 30) return 'Not bad. Give it another try.';
        return 'Keep practicing!';
    }

    reset() {
        this.state.reset();
    }
}

export default ScoreController;