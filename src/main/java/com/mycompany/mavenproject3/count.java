package com.mycompany.mavenproject3;

class Score {
    private int chinese;
    private int english;
    private int math;

    // 設定三科分數
    public void setScores(int a, int b, int c) {
        this.chinese = a;
        this.english = b;
        this.math = c;
    }

    // 傳回平均分數
    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    // 傳回成績等第
    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
