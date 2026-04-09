/*. Shape – Interface
Create an interface Shape with methods double area() and double perimeter(). Create Circle, Rectangle, and Square classes that implement the interface and calculate area and perimeter.
        In Main, create objects of all shapes and print their area and perimeter.*/
void main() {
    Shape circle = new Circle(5);
    IO.println("Circle area: " + circle.area());
    IO.println("Circle perimeter: "+circle.perimeter());

    Shape square = new Square(5);
    IO.println("Square area : " + square.area());
    IO.println("Square perimeter: " + square.perimeter());

    Shape rectangle = new Rectangle(5,6);
    IO.println("Ractangle area : "+ rectangle.area());
    IO.println("Rectangle perimeter: "+ rectangle.perimeter());

}
