package Aula1206.decorator;

public class DecoradorBarraVertical extends JanelaDecorator{
    public DecoradorBarraVertical(Janela janelaDecorada) {
        super(janelaDecorada);
    }
    public void draw() {
        drawBarraVertical();
        janelaDecorada.draw();
    }

    public void drawBarraVertical() {
        System.out.println("Desenhar uma barra vertical na janela");
    }
}
