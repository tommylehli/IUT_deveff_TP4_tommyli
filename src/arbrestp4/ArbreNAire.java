package arbrestp4;
import java.util.ArrayList;

public class ArbreNAire<T> {
    private T root;
    private ArrayList<ArbreNAire<T>> children;

    public ArbreNAire(T element) {
        this.root = element;
    }

    public ArbreNAire(T element, ArrayList<ArbreNAire<T>> children) {
        this.root = element;
        this.children = children;
    }

    public T getElement() {
        return this.root;
    }

    public void setElement(T newElem) {
        this.root = newElem;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public ArrayList<ArbreNAire<T>> getChildren() {
        return this.children;
    }

    public void setChildren(ArrayList<ArbreNAire<T>> children) {
        this.children = children;
    }

    public void addChild(ArbreNAire<T> child) {
        if (this.children == null) {
            this.children = new ArrayList<ArbreNAire<T>>();
        }
        this.children.add(child);
    }

    public String prefixe() {
        if (this.root == null) {
            return "";
        }

        String result = String.valueOf(this.root);
        if (getChildren() != null) {
            for (ArbreNAire<T> child: this.children) {
                result += ' ' + child.prefixe();
            }
        }
        return result;
    }

    public String postfixe() {
        if (this.root == null) {
            return "";
        }

        String result = "";
        if (getChildren() != null) {
            for (ArbreNAire<T> child: this.children) {
                result += child.postfixe() + ' ';
            }
        }
        result += String.valueOf(this.root);
        return result;
    }

    @Override
    public String toString() {
        return prefixe();
    }

    public static void main(String[] args) {
        //exo1.9
        ArrayList<ArbreNAire<String>> listHTML = new ArrayList<ArbreNAire<String>>();
        ArrayList<ArbreNAire<String>> listHead = new ArrayList<ArbreNAire<String>>();
        ArrayList<ArbreNAire<String>> listBody = new ArrayList<ArbreNAire<String>>();
        ArrayList<ArbreNAire<String>> listTitle = new ArrayList<ArbreNAire<String>>();
        ArrayList<ArbreNAire<String>> listH1 = new ArrayList<ArbreNAire<String>>();
        ArrayList<ArbreNAire<String>> listP = new ArrayList<ArbreNAire<String>>();

        ArbreNAire<String> pageTest = new ArbreNAire<String>("Page test");
        ArbreNAire<String> fermeTitle = new ArbreNAire<String>("</title>");
        listTitle.add(pageTest);
        listTitle.add(fermeTitle);
        ArbreNAire<String> arbreTitle = new ArbreNAire<String>("<title>", listTitle);

        ArbreNAire<String> pageNiveau = new ArbreNAire<String>("Titre niveau");
        ArbreNAire<String> fermeH1 = new ArbreNAire<String>("</h1>");
        listH1.add(pageNiveau);
        listH1.add(fermeH1);
        ArbreNAire<String> arbreH1 = new ArbreNAire<String>("<h1>", listH1);

        ArbreNAire<String> pageP = new ArbreNAire<String>("Ceci est un paragraphe");
        ArbreNAire<String> fermeP = new ArbreNAire<String>("</p>");
        listP.add(pageP);
        listP.add(fermeP);
        ArbreNAire<String> arbreP = new ArbreNAire<String>("<p>", listP);

        ArbreNAire<String> fermeHead = new ArbreNAire<String>("</head>");
        listHead.add(arbreTitle);
        listHead.add(fermeHead);
        ArbreNAire<String> arbreHead = new ArbreNAire<String>("<head>", listHead);

        ArbreNAire<String> fermeBody = new ArbreNAire<String>("</body>");
        listBody.add(arbreH1);
        listBody.add(arbreP);
        listBody.add(fermeBody);
        ArbreNAire<String> arbreBody = new ArbreNAire<String>("<body>", listBody);

        ArbreNAire<String> fermeHTML = new ArbreNAire<String>("</html>");
        listHTML.add(arbreHead);
        listHTML.add(arbreBody);
        listHTML.add(fermeHTML);
        ArbreNAire<String> arbreHTML = new ArbreNAire<String>("<html>", listHTML);



        //exo 2.1
        ArbreNAire<String> p4 = new ArbreNAire<String>("+");
        p4.addChild(new ArbreNAire<String>("3"));
        p4.addChild(new ArbreNAire<String>("4"));

        ArbreNAire<String> p3_1 = new ArbreNAire<String>("+");
        p3_1.addChild(new ArbreNAire<String>("1"));
        p3_1.addChild(p4);

        ArbreNAire<String> p2_1 = new ArbreNAire<String>("*");
        p2_1.addChild(p3_1);
        p2_1.addChild(new ArbreNAire<String>("3"));

        ArbreNAire<String> p2_2 = new ArbreNAire<String>("+");
        p2_2.addChild(new ArbreNAire<String>("2"));
        p2_2.addChild(new ArbreNAire<String>("3"));

        ArbreNAire<String> p1_1 = new ArbreNAire<String>("-");
        p1_1.addChild(new ArbreNAire<String>("9"));
        p1_1.addChild(p2_1);

        ArbreNAire<String> p1_2 = new ArbreNAire<String>("*");
        p1_2.addChild(p2_2);
        p1_2.addChild(new ArbreNAire<String>("5"));

        ArbreNAire<String> arbreCalcule = new ArbreNAire<String>("-");
        arbreCalcule.addChild(p1_2);
        arbreCalcule.addChild(p1_1);


        System.out.println(arbreHTML);
        System.out.println(arbreCalcule);
    }
}













