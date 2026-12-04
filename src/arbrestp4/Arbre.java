package arbrestp4;

public class Arbre<T> {

    private T root;
    private Arbre<T> leftArbre;
    private Arbre <T> rightArbre;

    public Arbre(T element){
        this.root = element;
        this.leftArbre = null;
        this.rightArbre = null;
    }

    public Arbre(T element, Arbre<T> leftArbre, Arbre<T> rightArbre) {
        this.root = element;
        this.leftArbre = leftArbre;
        this.rightArbre = rightArbre;
    }

    public T getElement() {
        return this.root;
    }

    public Arbre getLeftArbre() {
        return this.leftArbre;
    }

    public Arbre getRightArbre() {
        return this.rightArbre;
    }

    public void setElement(T newElem) {
        this.root = newElem;
    }

    public void setLeftArbre(T newElem) {
        this.leftArbre = new Arbre<T>(newElem);
    }

    public void setRightArbre(T newElem) {
        this.rightArbre = new Arbre<T>(newElem);
    }

    public boolean isEmpty() {
        return root == null;
    }


    public String prefixe() {
        if (this.root == null) {
            return "";
        }
        if (getLeftArbre() == null && getRightArbre() == null) {
            return String.valueOf(this.root);
        }
        return String.valueOf(this.root) + ' ' + getLeftArbre().prefixe() +  ' ' + getRightArbre().prefixe();
    }

    @Override
    public String toString() {
        return prefixe();
    }

    public static void main(String[] args) {
        Arbre<String> tree = new Arbre<String>("*", new Arbre<String>("+", new Arbre<String>("5"), new Arbre<String>("2")), new Arbre<String>("3"));
        System.out.println(tree);
        System.out.println(tree.prefixe());
    }

    public String postfixe() {
        if (this.root == null) {
            return "";
        }
        if (getLeftArbre() == null && getRightArbre() == null) {
            return String.valueOf(this.root);
        }
        String left = (getLeftArbre() != null) ? getLeftArbre().postfixe() + " " : "";
        String right = (getRightArbre() != null) ? getRightArbre().postfixe() + " " : "";
        return left + right + String.valueOf(this.root);
    }
}