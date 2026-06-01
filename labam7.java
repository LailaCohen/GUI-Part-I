package labam7;
import java.awt.*;//for b 
import java.awt.event.ActionEvent;
import java.awt.event.*;
import javax.swing.*; 
//k- i implements ActionListener so the class can handle the  button events
public class labam7 implements ActionListener {
		   JLabel jLab; 
		   labam7() { 
		    //Create a new JFrame container  
		        JFrame frame1 = new JFrame("Lab 7A Demo");          
		        //Give the frame an initial size  
		        frame1.setSize(275,100);          
		        //Terminate the program when user closes the application 
		        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);          
		        //Create a text-based label JLabel that says, “Welcome to Java Swing!” 
		        JLabel FirstLabel = new JLabel(" Welcome to Java Swing!");        
		        //Add FirstLabel to the content pane or frame1 
		        frame1.add(FirstLabel);         
		        //Display frame1 
		        frame1.setVisible(true); 
		    }      
		   //part 2 
		   void CreateBannerButton() { 
			   // a- I created  frame 2 with a title  which i thought it will show but it didn't so i added a.a
			   JFrame frame2=new JFrame("Are you legal to vote?");
			 //a.a i want to see the Q on the frame 
			   JLabel q=new JLabel("Are you legal to vote?");
					   frame2.add(q); 
				//----------for fun :) -------------------------- 
			   frame2.getContentPane().setBackground(new Color(0x96BAEA));// add some color 
				//-----------back to class work---------	   
			   //b-I used FlowLayout for it to be organized 
			   frame2.setLayout(new FlowLayout());
			   //c- i set the size (its still is resizible)  
			   frame2.setSize(300,300);
			   //d- this will actually close the program 
			   frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			   //e- the button 
			   JButton YesButton=new JButton("Yes");
			   JButton noButton=new JButton("No");
			   //f-so the button works 
			  YesButton.addActionListener(this);
			  noButton.addActionListener(this);
			   //g-i add the button to the frame 
			   frame2.add(YesButton);
			   frame2.add(noButton);
			   //h- i crated a label jLab 
			   jLab=new JLabel("press the button");
			   //i- add to frame 
			   frame2.add(jLab);
			   //j- to display 
			   frame2.setVisible(true);
		   }
		   //k -this is at the top
			   public void actionPerformed(ActionEvent ae) {
				   if(ae.getActionCommand().equals("Yes"))
					   jLab.setText("you pressed Yes .");
				   else
					   jLab.setText("You pressed No.");
			   }
		    public static void main(String args[]) { 
		        //Create the banner on the event dispatching thread. 
		        SwingUtilities.invokeLater(new Runnable() { 
		            public void run() { 
		            	labam7 obj= new labam7(); //
		              //l-I called this to open the second one 
		              obj.CreateBannerButton();
		            } 

		        }); 

		    } 
}
