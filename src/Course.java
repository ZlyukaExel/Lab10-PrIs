import java.util.Vector;

public class Course {
	public String _name;
	public int _id;
	public float _hours;
	public Vector<Lecturer> _teaches = new Vector<Lecturer>();
}