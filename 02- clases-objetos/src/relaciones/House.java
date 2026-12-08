package relaciones;

public class House {
    private Room room; // Composición - Relación fuerte
    private Door door; // Composición - Relación fuerte
    private Owner owner; // Asociación - Relación débil

    public House(Room room, Door door, Owner owner) {
        this.room = room;
        this.door = door;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "House{" +
                "room=" + room +
                ", door=" + door +
                ", owner=" + owner +
                '}';
    }
}
