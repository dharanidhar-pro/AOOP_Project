package case1.ports;
import case1.domain.*;
public interface RoutePlannerPort { Route calculate(Location origin, Location destination); }