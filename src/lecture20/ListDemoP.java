package lecture20;

import lecture3.WhileLoop;

import javax.swing.text.html.HTMLDocument;
import java.util.*;


public class ListDemoP
{
    public static void main(String[]arg)
    {
        List<String> list = new ArrayList<String>();
        list.add("Java");
        list.add("PHP");
        list.add("java");
        list.add(".net");
        System.out.println(list);
        List<Integer> l = new LinkedList<Integer>();
        l.add(10);
        l.add(50);
        l.add(100);
        l.add(70);
        System.out.println(l);
        Set<Integer> s=new LinkedHashSet<Integer>();
        s.add(111);
        s.add(222);
        s.add(333);
        s.add(999);
        s.add(333);
        System.out.println(s);
        Set<Integer> h=new HashSet<Integer>();
        h.add(11);
        h.add(202);
        h.add(33);
        h.add(909);
        h.add(33);
        System.out.println(h);
        Set<Integer> t=new TreeSet<>();
        t.add(11);
        t.add(202);
        t.add(33);
        t.add(909);
        t.add(33);
        System.out.println(t);
        for (String a :list)
        {
            if(a=="PHP")
            {
                 System.out.println(a);
            }
        }

        Iterator itr=list.iterator();
        while(itr.hasNext())
        {
          String s1=(String)itr.next();
            if (s1.equals("Java"))
            {
                System.out.println(s1);
            }
        }









    }
}
