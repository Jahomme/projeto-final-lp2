package br.universidade.libraryapi.sort;

import br.universidade.libraryapi.annotations.InfoAutor;
import org.springframework.stereotype.Component;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Component
@InfoAutor(nomes = {"Justo Fernandes"}, data = "08/12/2025")
public class Computer<T> {

    public void baguncar(List<T> lista) {
        Collections.shuffle(lista);
        System.out.println("\nLISTA BAGUNÇADA");
    }

    public void ordenar(List<T> lista, Comparator<T> comparator) {
        int n = lista.size();

        // Constrói o heap
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(lista, n, i, comparator);

        // Extrai elementos um a um
        for (int i = n - 1; i > 0; i--) {
            T temp = lista.get(0);
            lista.set(0, lista.get(i));
            lista.set(i, temp);
            heapify(lista, i, 0, comparator);
        }
    }

    private void heapify(List<T> lista, int n, int i, Comparator<T> comparator) {
        int maior = i;
        int esquerda = 2 * i + 1;
        int direita = 2 * i + 2;

        if (esquerda < n && comparator.compare(lista.get(esquerda), lista.get(maior)) > 0)
            maior = esquerda;

        if (direita < n && comparator.compare(lista.get(direita), lista.get(maior)) > 0)
            maior = direita;

        if (maior != i) {
            T troca = lista.get(i);
            lista.set(i, lista.get(maior));
            lista.set(maior, troca);
            heapify(lista, n, maior, comparator);
        }
    }
}