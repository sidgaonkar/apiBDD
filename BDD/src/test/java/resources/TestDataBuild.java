package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddPlace;

public class TestDataBuild {

    public AddPlace addPlacePayload() {
        AddPlace p = new AddPlace();

    p.setAccuracy(50);
    p.setAddress("29, side layout, cohen 09");
    p.setLanguage("French-IN");
    p.setName("Frontline house");
    p.setPhone_number("(+91) 983 893 3937");
    p.setWebsite("https://rahulshettyacademy.com");
    List<String> types = new ArrayList<String>();
    types.add("shoe park");
    types.add("shop");
    p.setTypes(types);

    pojo.Location l = new pojo.Location();
    l.setLat(-38.383494);
    l.setLng(33.427362);
    p.setLocation(l);

    return p;
    }
}
