import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

//input: problem   output: program
public class Main {
    private static FileWriter file;

    private static void show_tree(Anasint anasint,ParseTree tree){
        JFrame frame = new JFrame("Antlr ParseTree (OWL)");
        TreeViewer v = new TreeViewer(Arrays.asList(anasint.getRuleNames()),tree);
        JScrollPane panel = new JScrollPane(v);
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(1000,300);
        frame.setVisible(true);

    }

    private static void open_file(String f){
        try{
            file = new FileWriter(".//"+f.substring(0,f.length()-4)+".log");
        }catch(IOException e) {}
    }

    private static void close_file(){
        try{
            file.close();
        }catch(IOException e) {}
    }

    private static void write_file(String code){
        try{
            file.write(code);
        }catch(IOException e) {}
    }

    public static void main(String[] args) throws Exception{
        CharStream f = CharStreams.fromFileName(args[0]);
        Analex analex = new Analex(f);
        CommonTokenStream ts = new CommonTokenStream(analex);
        Anasint anasint = new Anasint(ts);
        ParseTree tree = anasint.ontology();
        show_tree(anasint,tree);
        Compiler compiler = new Compiler();
        String code = compiler.visit(tree);
        //String optimized_code = interpreter.visit(tree);
        open_file(args[0]);
        write_file(code);
        close_file();
        System.out.println(code);
    }
}
