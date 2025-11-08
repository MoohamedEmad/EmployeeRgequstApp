import java.util.Arrays;
import java.util.Date;
import java.text.SimpleDateFormat;
public class EmplooyeRequst {

    private String name;
    private int age;
    private char gender;
    private String joptitle;
    private double slaray;
    private boolean ismarrid;
    private Date applectionDate;
    private Child cheldren[];

    public EmplooyeRequst(String name, int age, char gender, String joptitle, double slaray, boolean ismarrid, Date applectionDate, Child cheldren[]) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.joptitle = joptitle;
        this.slaray = slaray;
        this.ismarrid = ismarrid;
        this.applectionDate = applectionDate;
        this.cheldren = cheldren;
    }

    @Override
    public String toString() {
        SimpleDateFormat time = new SimpleDateFormat("dd/MM/yyy");
        String theprint = "EmplooyeRequst : {" +
                "| name= " + name + '\'' +
                ",| age= " + age +
                ",| gender= " + gender +
                ",| joptitle= " + joptitle + '\'' +
                ",| slaray= " + slaray +
                ",| ismarrid= " + ismarrid +
                ",| applectionDate= " + time.format(applectionDate);
        if (cheldren != null && cheldren.length > 0) {
            theprint += " } \n     The Cheldren : \n";
            for (Child cheldrens : cheldren) {
                theprint += cheldrens.toString();
            }
        } else
            theprint += "|  No Cheldren !!  }";
        return theprint;
    }
    public double getSalary(){
        return slaray;
    }
    public String getName(){
        return name;
    }
}

