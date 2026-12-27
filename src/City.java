public class City{
    public final String name;
    public final String country;
    public final double lat;
    public final double lng;

    public City(String name, String country, double lat, double lng){
        this.name = name;
        this.country = country;
        this.lat = lat;
        this.lng = lng;
    }

    public String toString(){
        return name + ", " + country + " (" + lat + ", " + lng + ")";
    }
}