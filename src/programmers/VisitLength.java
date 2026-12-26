package programmers;

import java.util.*;

/*
프로그래머스 레벨 2.

방문 길이 문제.
*/

/*
이 문제의 핵심은 같은 경로는 카운트 하면 안된다.

이때 출발 경로와 도착 경로를 알면 된다.

만약에 출발 경로와 도착 경로가 같은 경우의 수가 있다면 그 경우의 수는 무시한다.

그리고 출발 경로와 도착 경로가 서로 반대여도 그 경우의 수는 무시한다.

예를 들어서 이런 경우다.

(0,0)에서 시작하니까 R이 있으면 출발 : (0,0) , 도착 : (1,0)

그런데 만약에 저런 좌표쌍을 다 담았으면 다음에 (0,0) -> (1,0)은 무시하면 된다.

그리고 출발 : (1,0) , 도착 : (0,0) 이러면 L을 이용한건데 (1,0) -> (0,0)

이것도 같은 경로다. 즉, 출발, 도착을 담았으면 도착, 출발도 고려해야한다.

------

(12/26) 해결하지 못한점.

(1,0) -> (0,0)에 대한 중복 제거는 완료.

단 (0,0) -> (1,0) 반대 케이스는 아직 제거 못함.
*/

class VisitLength {

  /*
  HashMap을 이용하여 출발 좌표, 도착 좌표를 담는 건 어떨까?
  */

  public int solution(String dirs) {

    int answer = 0;

    Map<Coordinate, Coordinate> coordinates = new HashMap<>(); // 출발 좌표와 도착 좌표들의 모음.

    int x_coordinate = 0; // x좌표
    int y_coordinate = 0; // y좌표

    for(int i = 0; i < dirs.length(); i++) {

      Coordinate start_coordinate = new Coordinate(x_coordinate, y_coordinate); // 출발 좌표를 담는 객체를 생성.

      switch(dirs.substring(i, i + 1)) { // 명령어 뽑아내기.
        case "U" :
          if(y_coordinate >= -5 && y_coordinate < 5) { // y좌표가 5일 때, 올라가면 영역을 벗어나서 5는 제외한다.
            y_coordinate = y_coordinate + 1;
          }
          break;
        case "D" :
          if(y_coordinate > -5 && y_coordinate <= 5) { // y좌표가 -5일 때, 내려가면 영역을 벗어나서 -5는 제외한다.
            y_coordinate = y_coordinate - 1;
          }
          break;
        case "L" :
          if(x_coordinate > -5 && x_coordinate <= 5) { // x좌표가 -5일 때, 왼쪽으로 가면 영역을 벗어나서 -5는 제외한다.
            x_coordinate = x_coordinate - 1;
          }
          break;
        case "R" :
          if(x_coordinate >= -5 && x_coordinate < 5) { // x좌표가 5일 때, 오른쪽으로 가면 영역을 벗어나서 5는 제외한다.
            x_coordinate = x_coordinate + 1;
          }
          break;
      }

      if(start_coordinate.getX_coordinate() == x_coordinate && start_coordinate.getY_coordinate() == y_coordinate) {
        // 좌표의 변동이 아예 없으면? 경로 포함 x
        continue;
      } else {
        // 변동이 있으면 일단 경로는 포함. (중복 경로 제거는 아래에서)
        coordinates.put(start_coordinate, new Coordinate(x_coordinate, y_coordinate));
      }

    }

    Set<Map.Entry<Coordinate, Coordinate>> entrySet = coordinates.entrySet(); // 출발 좌표, 도착 좌표를 각각 알아내기 위해 entrySet을 활용.

    Set<Coordinate> removeSet = new HashSet<>(); // 제거해야 할 요소들 모음

    for(Map.Entry<Coordinate, Coordinate> entry : entrySet) {

      Coordinate startCoordinate = entry.getKey(); // 출발 좌표 뽑아내기
      Coordinate endCoordinate = entry.getValue(); // 도착 좌표 뽑아내기

      if(removeSet.contains(startCoordinate)) {

        // 이 조건을 넣은 이유는 간단하다.
        /*
        예를 들어서, (1,0) -> (0,0) 이렇게 출발, 도착 경로의 쌍이 많으면

        아래 로직에서 제거할 쌍들을 담는다.

        담는 행위만 했기 때문에 또 (1,0) -> (0,0) 쌍을 마주친다면 문제가 생긴다.

        한번이라도 제거할 set에 있으면 생략한다.
        */


        continue;
      }

      for(Coordinate key : coordinates.keySet()) {
        if(startCoordinate != key) { // 맵의 key값이랑 위에서 출발 좌표 뽑아낸 객체랑 참조값이 서로 다른 경우에만 실행.
          // 왜냐하면 경로가 중복되는건 제거해야 하는건 맞는데 1개는 남겨야 한다.
          if(startCoordinate.getX_coordinate() == key.getX_coordinate() &&
              startCoordinate.getY_coordinate() == key.getY_coordinate() &&
              endCoordinate.getX_coordinate() == coordinates.get(key).getX_coordinate() &&
              endCoordinate.getY_coordinate() == coordinates.get(key).getY_coordinate()
          ) { // 출발 좌표와 도착 좌표가 싹 다 같은 경우는 제거하기.
            removeSet.add(key); // 제거할 경로 담기. (중복을 제거하기 위함)
          }
        }

      }

    }

    for(Coordinate removeCoordinate : removeSet) {
      coordinates.remove(removeCoordinate); // 제거하기.
    }


    return coordinates.size(); // 중복 제거한 경로의 수를 반환.

  }

  public static void main(String[] args) {

    VisitLength visitLength = new VisitLength();

    String dirs = "ULURRDLLU";

    System.out.println(visitLength.solution(dirs));


  }

}
