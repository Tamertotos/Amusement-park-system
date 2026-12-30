package park;

import jakarta.persistence.*;

@Entity
@Table(name = "PARK")
public class Park {
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name = "SIZE", nullable = false)
    private Size size;

    @Column(name = "LOCATION", nullable = false)
    private Location location;


    public Park(Size size, Location location) {
        this.size = size;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
