package org.example;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws JAXBException {
        Scanner teclado = new Scanner(System.in);


        Libreria lib = new Libreria("Las hojas", "Getafe");
        lib.getLibros().add(new Libro("Cervantes","Quijote","El barco de vapor","1234","15€"));
        lib.getLibros().add(new Libro("Fernando de Rojas", "La celestina", "Hacendado","5678","20€"));
        // 4
        lib.getLibros().add(new Libro("Cervantes", "Mortadelo y filemon", "Planeta", "3333", "12€"));

        // Creamos el contexto jaxb
        JAXBContext contexto = JAXBContext.newInstance(Libreria.class);


        System.out.println("Escribe el nombre de un autor: ");
        String nombre = teclado.nextLine();

        // 3
        List<Libro> listaLibros = new ArrayList<>();
        for (Libro libro : lib.getLibros()) {
            if (libro.getAutor().equals(nombre)) {
                listaLibros.add(libro);
                System.out.println(libro+"\n\n\n\n");
            }
        }


        //Marshalling --> objetos Java a XML
        Marshaller m = contexto.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        System.out.println("Generando XML...");
        m.marshal(lib, new File("libreria.xml"));
        m.marshal(lib, System.out);

        //Unmarshalling XML a objeto Java
//        System.out.println("Leemos xml");
//        Unmarshaller um = contexto.createUnmarshaller();
//        Libreria lib2 = (Libreria) um.unmarshal(new File("libreria.xml"));
//        System.out.println(lib2);

        leerXML();

    }

    // 2
public static void leerXML() {
    try {
        File file = new File("libreria.xml");
        if (!file.exists()) {
            System.out.println("Nanai chacho");
            return;
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(file);

        NodeList libros = doc.getElementsByTagName("Libro");

        for (int i = 0; i < libros.getLength(); i++) {
            Node nodo = libros.item(i);
            if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) nodo;
                String titulo = element.getElementsByTagName("titulo").item(0).getTextContent();

                System.out.println("Datos leidos con exito");
                System.out.println("Titulo: " + titulo);
            }

        }
    } catch (ParserConfigurationException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    } catch (SAXException e) {
        throw new RuntimeException(e);
    }
}
}