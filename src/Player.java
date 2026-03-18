public class Player {

    private String name;
    private String position;
    private int heartrate;
    private int CollisionCount;


    Player(String name, String position, int heartrate, int CollisionCount) {

        this.name = name;
        this.position = position;
        this.heartrate = heartrate;
        this.CollisionCount = CollisionCount;
    }

    public void setPosition(String newPosition) {

        this.position =newPosition;
}

    public String getPosition() {
        return position;
    }

    public int getheartrate() {
        return heartrate;
    }

    public String getName() {

        return name;
    }

    @Override
    public String toString() {
        return name + " - " + position + " - Heartrate: " + heartrate + " CollisionCount" + " " +  CollisionCount;
    }

    public String getCollisionCount() {
        return String.valueOf(CollisionCount);
    }

    public String getHeartrate() {
        return String.valueOf(heartrate);
    }

}
