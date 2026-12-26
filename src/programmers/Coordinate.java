package programmers;

import java.util.Objects;

public class Coordinate {

  private int x_coordinate; // x좌표
  private int y_coordinate; // y좌표

  public Coordinate(int x, int y) {
    this.x_coordinate = x;
    this.y_coordinate = y;
  }

  public int getX_coordinate() {
    return x_coordinate;
  }

  public void setX_coordinate(int x_coordinate) {
    this.x_coordinate = x_coordinate;
  }

  public int getY_coordinate() {
    return y_coordinate;
  }

  public void setY_coordinate(int y_coordinate) {
    this.y_coordinate = y_coordinate;
  }

}
