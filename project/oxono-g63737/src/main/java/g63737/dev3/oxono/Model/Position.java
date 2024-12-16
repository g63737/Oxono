package g63737.dev3.oxono.Model;

import java.util.Objects;

public class Position {

    private int x;
    private int y;

    /**
     * Represents a position on the game board using Cartesian coordinates (x, y).
     *
     * The {@link Position} class provides methods to manipulate and retrieve the coordinates
     * of a position. It supports moving the position in a specific direction using the
     * {@link Directions} enum and overrides methods for equality and hash-based collections.
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    /**
     * Returns the x-coordinate of the position.
     *
     * @return The x-coordinate.
     */
    public int getX() {
        return x;
    }


    /**
     * Updates the x-coordinate of the position.
     *
     * @param x The new x-coordinate.
     */
    public void setX(int x) {
        this.x = x;
    }


    /**
     * Moves the position in a specified direction.
     *
     * @param d The direction to move in, specified as a {@link Directions} enum.
     * @return A new {@link Position} object representing the updated position after the move.
     */

    public Position move(Directions d)
    {
        return new Position(x + d.getRow(), y + d.getCol());
    }

    /**
     * Returns the y-coordinate of the position.
     *
     * @return The y-coordinate.
     */
    public int getY() {
        return y;
    }
    /**
     * Updates the y-coordinate of the position.
     *
     * @param y The new y-coordinate.
     */

    public void setY(int y) {
        this.y = y;
    }

    /**
     * Returns a string representation of the position.
     *
     * @return A string in the format "Position{x=..., y=...}".
     */
    @Override
    public String toString() {
        return "Position{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    /**
     * Compares this position with another object for equality.
     *
     * @param o The object to compare with.
     * @return true if the object is a {@link Position} with the same x and y coordinates, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }

    /**
     * Returns a hash code value for the position, based on its coordinates.
     *
     * @return The hash code of the position.
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
