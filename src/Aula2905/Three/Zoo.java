package Aula2905.Three;
import java.util.ArrayList;
import java.util.Iterator;


public class Zoo implements Animal{
    private final ArrayList<Animal> animais = new ArrayList<>();
    public boolean removeAnimal(Animal animal) {
        if (!animais.contains(animal)) {
            return false;
        } else {
            animais.remove(animal);
            return true;
        }
    }
    public Boolean addAnimal (Animal animal) {
        if (animais.contains(animal)) {
            return false;
        } else {
            animais.remove(animal);
            return false;
        }
    }

    @Override
    public void nome() {
        animais.forEach(Animal::nome);
    }

    @Override
    public void descricao() {
        animais.forEach(Animal::descricao);
    }

    public void execusao() {
        nome();
        descricao();
    }

    public boolean conteins(Animal animal){
        return animais.contains(animal);
    }

    public boolean isEmpty(){
        return animais.isEmpty();
    }

    public Iterator<Animal> interator() {
        return animais.iterator();
    }
}
