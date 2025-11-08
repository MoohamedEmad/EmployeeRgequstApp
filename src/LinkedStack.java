
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class LinkedStack {
    class Node {
        EmplooyeRequst element;
        Node next;

        public Node(EmplooyeRequst data) {
            this.element = data;

        }
    }

    Node top;
    int size;

    public boolean isEmpty() {
        if (top == null)
            return true;
        return false;
    }

    public int getSize() {
        return size;

    }

    public void push(EmplooyeRequst data) {
        Node newnode = new Node(data);
        if (isEmpty()) {
            top = newnode;
        } else
            newnode.next = top;
        top = newnode;
        size++;

        // ^  newnod:top  .بعد الربط نقلنا التوب على العنصر لجديد لربط العناصر الي بعدها بنفس طريقه
        //  |  newnode.next->lastnode .و خلينا النود لجديدة تنربط بالي قبلها عن طريق مؤشر التوب
        //   |  lastnode:top .واقف التوب عند العنصر الاخير
    }
    public void addAplication() throws ParseException {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the name :"  );
        String name=scanner.nextLine();
        System.out.println("Enter the age :"  );
        int age=Integer.parseInt(scanner.nextLine());
        System.out.println("Enter the  gender M/F :"  );
        char gender=scanner.nextLine().charAt(0);
        System.out.println("Enter the jopTitle :"  );
        String joptitle=scanner.nextLine();
        System.out.println("Enter the expectSalary :"  );
        double salary=Double.parseDouble(scanner.nextLine());
        System.out.println(" Are you marrid? (True/False):"  );
        boolean marrid=Boolean.parseBoolean(scanner.nextLine());
        System.out.println("Enter the Applecation Date (dd/MM/yyy) :"  );
        Date date =new SimpleDateFormat("dd/MM/yyy").parse(scanner.nextLine());
        System.out.println("Enter the num of cheldren :"  );
        int numcheldren =scanner.nextInt();
        Child cheldren []=new Child[numcheldren];
        for (int i =0;i<numcheldren;i++){
            System.out.println("child :"+ (i+1));
            System.out.println("Enter The Child Name");
            String nameChild=scanner.next();
            System.out.println("Enter The Child Age");
            int ageChild =scanner.nextInt();
            cheldren[i]=new Child(nameChild,ageChild);
        }
        EmplooyeRequst requst=new EmplooyeRequst(name,age,gender,joptitle,salary,marrid,date,cheldren);
        push(requst);
// الان ال push بدها obj  ينضاف داخلها عملنا constractour بياخد كل القيم وبيخزنهم فنشئ obj نضع الobj داخل الpush




    }

    public EmplooyeRequst pop() {
        if (isEmpty())
            return null;
        EmplooyeRequst tempelement = top.element;
        top = top.next;
        size--;
        return tempelement;
    }

    public EmplooyeRequst peek() {
        if (isEmpty())
            return null;
        return top.element;
    }

    public void FindByName(String name) {
        Node cur = top;
        while (cur != null) {
            if (cur.element.getName().equalsIgnoreCase(name)) {
                System.out.println("The Elemnt is :" + cur.element);
            }
            cur = cur.next;
        }
        System.out.println("NO Element name like: " + name);

    }
    //انشئنا متغير  cur يلف يلف على كل العناصر وفي كل عنصر يلف عليه يقارن بين الاسم الحالي بالاسم المدخل اذا كانا متساويين يرجع العنصر كاملا

    public void maxminSalary() {
        if (isEmpty()) {
            System.out.println("the Requsts is Empty");
            return;
        }
        Node cur=top;
        EmplooyeRequst max=cur.element;
        EmplooyeRequst min=cur.element;
        while (cur!=null) {
            if (cur.element.getSalary() > max.getSalary()) {
                max = cur.element;
            }
            if (cur.element.getSalary() <min.getSalary()) {
                min = cur.element;
            }
            cur=cur.next;
        }
        System.out.println("the max Salary: "+max );
        System.out.println("the min Salary: "+min );
    }
    // انشئنا متغير curواقف عند التوب  وانشئنا متغيرين max and min بيرجعو obj هيكونو واقفين عن اخر عنصر انضاف ثم يتحرك cur عل كل العناصر ويقارن في كل عنصر salary الحالي ب salary الي في الobj الي مخزن في max and min اذا كان اقل او اكثر من الي مخزن يتم تخزينه بدل المخزن سابقا

    @Override
    public String toString() {
        String theprint="";
        Node cur=top;
        while (cur!=null){
            theprint+=cur.element.toString();
            cur=cur.next;
        }
        return theprint;      // ننشئ متغير يأشر على اعلى عنصر ثم يمسك العنصر الاعلى ويطبع عناصره باستخدام الto string ثم يمشي الcur خطوة للوراء ويدور الوب حتى يصبح اخر عنصر فارغ ونضع كل القيم المطبعة في متغير string حتى نعمل له return as data type :String
    }


}
