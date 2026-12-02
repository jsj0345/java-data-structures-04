package programmers;

/*
어떤 자료 구조를 이용할지 생각해보기.
*/

class PairRemover {

  public int solution(String s) {
    int answer = -1;

    while(true) {

      String beforeString = "";
      String afterString = "";
      //System.out.println(s); // 디버깅 용도.


      for(int i = 0; i < s.length(); i++) {

        if(i <= s.length() - 2 && s.length() != 0) { // afterString에서 s.length() - 1번째까지 보기 때문에 조건에는 s.length() - 2보다 작거나 같을 때로 걸어뒀다.

          /*
          s.length() != 0 은
          전부 다 제거 한 경우를 제외한 것이다.
          */

          beforeString = s.substring(i, i + 1); // 이전 문자열
          afterString = s.substring(i + 1, i + 2); // 다음 문자열

          if(beforeString.equals(afterString)) { // 같은 문자열이 연속적으로 있다면
            s = s.replaceFirst(beforeString + afterString, ""); // 연속적인 부분을 제거해야한다.

            /*
            단, 그냥 제거하는 것이 아니다.

            예를 들어, baabaa라면 aa는 같은 문자열이 연속적으로 있는 경우이다.
            앞부분의 aa만 없애야 하는 것이 문제에서 원하는 요구사항이기 때문에
            replaceFirst 메서드를 활용했다.
            */

            if(i == 0) {
              i = -1;
            } else {
              i = i - 2;
            }

            /*
            이전 문자열에서도 중복되는게 있는지를 체크해야함.
            i++라는 증감식이 있으니 0일 때와 0이 아닐 때를 분류.
            */

            //break;
          }

        } else { // s.length() - 1번째까지 순회를 했을 때 인데 위 조건문에서는 같은 문자열이 연속적으로 있을 때 계속 제거하기 때문에
          // 같은 문자열이 연속적이지 않은 문자열만 남아 있을 때는 answer -> 0을 할당.

          answer = 0;
          break;

        }

      }


      if(answer != -1 || s.length() == 0) {

        /*
        s.length() == 0 을 걸어둔 이유는 문자열의 길이가 0일 때, for문을 거치지 않기 때문에 여기에 조건을 걸어둠.
        */

        if(s.length() == 0) {
          answer = 1;
        }

        break;
      }

    }


    return answer;
  }

  public static void main(String[] args) {
    PairRemover pairRemover = new PairRemover();

    String s = "baabaa";

    System.out.println(pairRemover.solution(s));

    s = "cdcd";

    System.out.println(pairRemover.solution(s));
  }

}
