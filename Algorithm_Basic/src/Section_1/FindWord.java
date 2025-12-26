package Section_1;

/*
1. 문자 찾기
- 설명
    한개의 문자열을 입력받고, 특정 문자를 입력받아 해당 특정 문자가 입력받은 문자열에 몇개 존재하는지
    알아내는 프로그램 작성

- 입력
    첫줄에는 문자열이 주어지고, 두 번째 줄에 문자가 주어진다.
    문자열은 영어 알파벳으로만 구성된다.

- 출력
    첫 줄에 해당 문자의 개수를 출력한다.
*/

import java.util.Scanner;

public class FindWord {
    public static int solution(String str, char c) {
        int answer = 0;
        str = str.toLowerCase();
        c = Character.toLowerCase(c);
        char[] arr = str.toCharArray();

        for (char c1 : arr) {
            if(c1 == c) answer++;
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String input1 = in.next();
        char input2 = in.next().charAt(0);
        System.out.println(solution(input1, input2));
        return ;
    }
}
