package com.example.calculator2;

import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) { // 계산기 1번 과제
        Calculator calculator = new Calculator();
        Scanner sc = new Scanner(System.in);

        int num1 = 0;
        int num2 = 0;
        char ch = ' ';
        String input = "";

        System.out.println("Hello, Calculator!");
        while (true) { // exit 문자열을 입력하기 전까지
            int result = 0; // 계산기 결과값 반환
            // step 1 - 숫자 2개 받고, 사칙연산 될 문자, exit 입력 될 때까지 계속

            while (true) { // 첫번째 입력 처리문
                System.out.print("첫번째 숫자를 입력 해주세요 : ");

                input = sc.nextLine(); // 엔터키 방지를 위해 일단 string으로 입력 받음
                if (input.isEmpty()) { // 엔터키 방지
                    System.out.println("숫자만 입력 해주세요");
                } else {
                    num1 = Integer.parseInt(input); // string을 int로 parse
                    if (num1 < 0) // 0보다 커야 하고
                        System.out.println("양의 정수만 입력 해주세요");
                    else {
                        break;
                    }
                }
            }

            while (true) { // 두번째 숫자 입력 처리문
                System.out.print("두번째 숫자를 입력 해주세요 : ");

                input = sc.nextLine();
                if (input.isEmpty()) {
                    System.out.println("숫자만 입력 해주세요");
                } else {
                    num2 = Integer.parseInt(input);
                    if (num2 < 0) // 0보다 커야 하고
                        System.out.println("양의 정수만 입력 해주세요");
                    else {
                        break;
                    }
                }
            }

            while (true) { // 사칙연산 처리문
                System.out.print("사칙연산 기호를 입력 해주세요 : ");
                ch = sc.next().charAt(0);

                if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                    result = calculator.calculate(num1, num2, ch);
                    sc.nextLine();
                    break;
                } else {
                    System.out.println("사칙연산만 입력 가능합니다");
                }

            }
            if (ch == '/' && num2 == 0) {
                System.out.println("계산 결과 = 0으로 나눌 수 없습니다.");
            } else {
                System.out.println("계산 결과 = " + result);
            }

            System.out.println("저장 된 계산 결과 list = " + calculator.getResultList());

            if (calculator.getResultList().size() > 5) {
                calculator.removeResult();
            }

            // 1개 삭제후 다시 결과 출력
            System.out.println("1개 삭제 후 저장 된 계산 결과 list = " + calculator.getResultList());

            // while문 종료 선언
            System.out.println("더 계산하시겠습니까? (yes = enter Key)(exit 입력 시 종료)");
            // 엔터키 치면 처음으로 다시 넘어가게 만들기
            String exit = sc.nextLine(); // sc.next(); -> sc.nextLine(); 으로 수정

            if (exit.equals("exit")) {
                break;
            }
        }


    }


}
