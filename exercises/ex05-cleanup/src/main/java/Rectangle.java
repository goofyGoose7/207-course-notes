/**
 * An entity representing a Rectangle with a height and width.
 */

public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a new Rectangle object.
   *
   * @param w width.
   * @param h height.
   */
  public Rectangle(double w, double h){
      this.width = w;
      this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return area of rectangle
   */
  public double area(){
      return width * height;
  }

  /**
   * Scales the rectangle by a factor.
   *
   * @param factor factor for scaling.
   */
  public void scale(double factor){
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether the given rectangle is larger than this rectangle in area.
   *
   * @param other other rectangle.
   * @return true is other has larger area than this rectangle, false otherwise.
   */
  public boolean isLargerThan(Rectangle other){
    return this.area() > other.area();
  }
}
