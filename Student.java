public class Student {

    private int id;
    private String name;
    private String course;
    private double cgpa;

    public Student(int id, String name, String course, double cgpa){
        this.id = id;
        this.name = name;
        this.course = course;
        this.cgpa = cgpa;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }
    public String getCourse(){
        return course;
    }
    public double getCgpa(){
        return cgpa;
    }

    public void setId(int id){
        if(id>0){
            this.id= id;
        }
    }
    public void setName(String name){
        if(name != null && !name.trim().isEmpty()){
            this.name = name;
        }
    }
    public void setCourse(String course){
        if(course !=null && !course.trim().isEmpty()){
            this.course = course;
        }
    }
    public void setCgpa(double cgpa){
        if(cgpa > 0.0 && cgpa<10.0){
            this.cgpa = cgpa;
        }
    }

    @Override
    public String toString() {
        return "ID:" + id + " | Name:" + name + "| Course: " + course + "| Cgpa:" + cgpa;
    }
    
}