package programmers;

import java.util.*;

/*
공백 문자에 대한 처리는 어떻게 해야할까?
연속적으로 나오는 경우를 고려해야 한다.
*/
class JadenCase {

  public String solution(String s) {
    String answer = ""; // 정답을 담기 위한 변수
    String conversionStr = ""; // 변환한 문자열

    String[] s1 = s.split(" "); // 공백을 두고 문자열들 분리.

    for(int i = 0; i < s1.length; i++) {
      if(!s1[i].isEmpty()) { // 빈 문자열이면 아래 과정을 수행 할 수 없다.
        /*
        따라서, 조건에 빈 문자열이 아닐 때의 조건을 걸어두어야 한다.
        */

        String subStr = s1[i].substring(0, 1); // 0번째 문자열 추출.
        String subStr2 = s1[i].substring(1); // 0번째 문자열의 인덱스 1번부터 끝번호까지 추출.

        try {
          int parsingNumber = Integer.parseInt(subStr); // 첫 번째 문자를 정수로 변환하며, 변환할 수 없는 경우 예외 발생.
          conversionStr = String.valueOf(parsingNumber)  + subStr2.toLowerCase(); // 숫자 + 나머지 문자열 소문자로
        } catch (Exception e) {
          // 정상적으로 변환하지 못한다면
          conversionStr = subStr.toUpperCase() + subStr2.toLowerCase(); // 인덱스 0번 문자열은 대문자, 나머지는 소문자
        }
      }

      // stringList.add(conversionStr);
      if(i <= s1.length - 2) {

        if(s1[i].equals("")) {
          answer = answer + s1[i].replace("", " "); // 공백이였던 문자열을 " "로 수정.
          /*
          예를 들어, AB  CD (공백 두 칸)가 있으면
          split(" ")에 의해 두 공백 사이에 빈 문자열("")이 생성된다.
          따라서 빈 문자열을 공백으로 변환하여 원본 공백을 유지한다.
          */
          continue;
        }

        answer = answer + conversionStr + " "; // 마지막 인덱스 - 1 번째 까지는 " "를 붙여서 공백 두기.

        /*
        공백이 두칸으로 연속적으로 나온다고 해도 상관이 없는게
        이전에 answer에서 " "을 따로 추가해주기 때문에 상관없다.
        */

      } else if(i == s1.length - 1) {

        answer = answer + conversionStr; // 마지막 인덱스는 그냥 합치기

        /*
        조건문을 아래에 둔 이유는
        split으로 " "을 구분자로 두면
        맨 끝에 있는 공백은 제외된다.
        그래서 만약에 " "으로 끝나면 answer에 더해줘야 한다. (물론 answer에 대한 처리를 다 하고나서 추가적인 작업으로 해야함.)
        */

        if(s.endsWith(" ")) { // 만약에 끝에 공백이 있다면?
          answer = answer + s.substring(s.length() - 1); // 공백은 유지해야하므로 합치기
        }

      }

      // System.out.println(conversionStr); // 디버깅 용도
    }

    return answer;
  }

  public static void main(String[] args) {

    JadenCase jadenCase = new JadenCase();

    String s = "3people unFollowed me";

    System.out.println(jadenCase.solution(s));

    s = "for the last week";
    System.out.println(jadenCase.solution(s));
  }

}
