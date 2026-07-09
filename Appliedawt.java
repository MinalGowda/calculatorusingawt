
import java.awt.*;
import java.awt.event.*;

class calculator extends Frame implements ActionListener{
    
    Button b[];
    TextField tf;
    
    String names[]={
    "7","8","9","/",
    "4","5","6","*",
    "1","2","3","-",
    "C","0","=","+"};
    
    String text="";
    Double num1,num2;
    char operator;
    
    public calculator(){
        super("calculator app");
        
        tf=new TextField(20);
        tf.setEditable(false);
        add(tf,BorderLayout.NORTH);
        
        
        Panel p=new Panel();
        p.setLayout(new GridLayout(4,4));
        
        b=new Button[16];
        for(int i=0;i<16;i++)
        {
            b[i]=new Button(names[i]);
            b[i].addActionListener(this);
            p.add(b[i]);
        }
        add(p,BorderLayout.CENTER);
        
    }

    public void actionPerformed(ActionEvent e) {
        Button b=(Button)e.getSource();
        String s=(b.getLabel());
        
        if(s.matches("[0-9]"))
        {
            text+=s;
            tf.setText(text);
        }
        
        else if(s.equals("+")||s.equals("*")
                ||s.equals("-")||s.equals("/"))
        {
            if(!text.equals(""))
            {
                num1=Double.parseDouble(text);
                operator=s.charAt(0);
                text="";
                tf.setText("");  
            }
        }
            else if(s.equals("="))
            {
                if(!text.equals(""))
                {
                num2=Double.parseDouble(text);
                double result=0;
                
                switch(operator)
                {
                    case '+':
                        result=num1+num2;
                        break;
                    case '-':
                        result=num1-num2;
                        break;
                    case '*':
                        result=num1*num2;
                        break;    
                    case '/':
                        if(num2!=0)
                          result=num1/num2;
                        else{
                        tf.setText("can't divide by 0");
                        s="";
                        return;
                        }
                        break;
                }
                tf.setText(String.valueOf(result));
                text=String.valueOf(result);
           }
        }
                if(s.matches("C"))
                {
                    text="";
                    num1=0.0;
                    num2=0.0;
                    tf.setText("");
                            
                }
                }
            
        }
    
    

public class Appliedawt {

    public static void main(String[] args) {
        calculator c=new calculator();
        c.setSize(400,400);
        c.setVisible(true);
    }
    
}
