package com.example.calculator2;

import java.util.ArrayList;

public class Calculator {
    // ArrayList로 결과 값 저장 시킨다.
    private ArrayList<Integer> resultList = new ArrayList<Integer>();

    public int calculate(int num1, int num2, char ch) {
        int result = 0;

        switch (ch) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("분모에 0이 오면 안됩니다");
                    return 0;
                } else {
                    result = num1 / num2;
                }
                break;

            default:
                System.out.println("사칙연산만 입력 가능합니다");
        }
        resultList.add(result); // ArrayList에 저장
        return result;
    }

    public ArrayList<Integer> getResultList() {
        return this.resultList; // getter는 반환 해줘야 함
    }

    public void setResultList(ArrayList<Integer> resultList) { // setter
        this.resultList = resultList; // setter는 반환 필요 없음
    }

    public void removeResult() {
        if (!resultList.isEmpty()) { // 프로그램이 왜 오류 나는지 몰랐음.
            resultList.remove(0);
            System.out.println("첫번째 계산 결과가 삭제 되었습니다.");
        } else {
            System.out.println("삭제한 계산 결과가 없습니다.");
        }
    }
}

