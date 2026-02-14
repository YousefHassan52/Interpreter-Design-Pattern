import java.util.HashMap;
import java.util.Map;

public class Context {
    Map<String, Integer> map = new HashMap<>();

    public void setMap(String variable, int value) {
        map.put(variable, value);
    }
    public int getMap(String variable) {
        return map.get(variable);
    }
}
