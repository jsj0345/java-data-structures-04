package programmers;

import java.util.Arrays;
import java.util.*;

class SkillTree {

  public int solution(String skill, String[] skill_trees) {
    int answer = 0;

    List<String> skillTreeList = new ArrayList<>(); // 어차피 중복 안되니까 Set을 활용.

    for(int i = 0; i < skill_trees.length; i++) {
      skillTreeList.add(skill_trees[i]);
      // 먼저 Set에다가 각 스킬들을 넣기
    }

    /*
    현재 코드의 문제점

    1. 중간에 배워야 할 선행 스킬을 건너뛰고 후행 스킬을 배우는 경우를 고려하지 못함.
       - 예: skill = "CBD", skill_tree = "CD"
    2. 선행 스킬 순서에 해당하는 스킬을 하나도 배우지 않은 경우를 고려하지 못함.
       - 예: skill = "CBD", skill_tree = "XYZ"

    추후 위 예외 케이스에 대한 판정 로직을 수정할 예정.
    */

    for(String skillTree : skillTreeList) {

      int before_index = 0; // 예를 들어 skill에 "CBD"가 있다면 skillTreeSet을 순회하는 요소들의 C의 위치를 보관하기 위한 변수.
      int after_index = 0; // 그리고 CBD에서 B의 위치를 보관함. 이때, before_index와 after_index의 위치값을 비교하기 위해 보관.
      String skillOrder = "";
      boolean canLearn = false; // 처음엔 false로

      for(int i = 0; i < skill.length(); i++) {

        if(i <= skill.length() - 2) { // (i, i + 1)번째까지만 비교해야하므로 조건을 걸어둠.
          String precedingSkill = skill.substring(i, i + 1); // CBD에서 차례대로 비교하기 위해 문자열을 하나씩만 추출.
          // System.out.println(precedingSkill); // 디버깅 용도

          if(skillTree.contains(precedingSkill)) { // 맨 처음은 비교할 인덱스가 없어서 조건에 i != 0을 추가.

            if(i == 0) {
              before_index = skillTree.indexOf(precedingSkill);
              skillOrder = skillOrder + skillTree.substring(before_index, before_index + 1);
              continue;
            } else {
              after_index = skillTree.indexOf(precedingSkill);
            }

            if(before_index > after_index) { // 만약에 선행 스킬의 위치가 더 뒤에 있다면 올바르지 않은 스킬트리여서 false로 할당.
              break;
            }

            before_index = after_index;

            skillOrder = skillOrder + skillTree.substring(before_index, before_index + 1);

          } // else { // skill의 문자열을 포함하지 않는다면

          /*
          여기 else 문을 주석으로 둔 이유는 다음과 같다.

          만약에 skill이 ABC인데 skillTree에 있는 스킬이 XYZ면 상관 없기 때문이다.

           */

          //}

        } else {

          String precedingSkill = skill.substring(i);
          // System.out.println(precedingSkill);

          if(skillTree.contains(precedingSkill)) {

            after_index = skillTree.indexOf(precedingSkill);

            if(before_index > after_index) { // 만약에 선행 스킬의 위치가 더 뒤에 있다면 올바르지 않은 스킬트리여서 false로 할당.
              break;
            } else /* if(skillTree.contains(skill.substring(0, 1))) */ {

              skillOrder = skillOrder + skillTree.substring(after_index, after_index + 1);

              /*
              마지막 꺼를 포함 안시킨다고 해서 바로 canLearn = true; 로 하는게 아니라
              skillOrder와 skill을 비교해야함.
              */

              String skillOrder2 = ""; // skill의 문자열을 차근차근 합치기 위해 만든 변수. (비교 하기 위함.)

              for(int j = 0; j < skill.length(); j++) {

                skillOrder2 = skillOrder2 + skill.substring(j, j + 1);

                if(skillOrder2.equals(skillOrder)) {
                  canLearn = true;
                }

              }


            }

          } else  {

            if(skillOrder.equals("")) {
              canLearn = true;
            }

            /*
            마지막 꺼를 포함 안시킨다고 해서 바로 canLearn = true; 로 하는게 아니라
            skillOrder와 skill을 비교해야함.

            아예 포함 안하는 경우도 생각해야함.
            */

            String skillOrder2 = "";

            for(int j = 0; j < skill.length(); j++) {

              skillOrder2 = skillOrder2 + skill.substring(j, j + 1);

              if(skillOrder2.equals(skillOrder)) {
                canLearn = true;
              }

            }

          }


        }

      }

      if (canLearn) {
        System.out.println(skillTree);
        answer = answer + 1;
      }

    }

    return answer;
  }

  public static void main(String[] args) {

    SkillTree skillTree = new SkillTree();

    String skill = "CBD";
    String[] skill_trees = new String[]{"BACDE", "CBADF", "AECB", "BDA"};

    System.out.println(skillTree.solution(skill, skill_trees));

  }

}
