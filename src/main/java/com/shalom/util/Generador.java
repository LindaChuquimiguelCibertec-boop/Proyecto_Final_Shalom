package com.shalom.util; // O el paquete que prefieras

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import com.shalom.entity.Pedido; // Tu nueva entidad de Spring Boot
import java.io.OutputStream;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Generador {

    public static void crearReporteGeneral(List<Pedido> lista, OutputStream out) {
        Document documento = new Document(PageSize.A4.rotate(), 30, 30, 30, 30);
        
        try {
            PdfWriter writer = PdfWriter.getInstance(documento, out);
            
            HeaderFooter footer = new HeaderFooter(new Phrase("Página: ", new Font(Font.HELVETICA, 8)), true);
            footer.setBorder(Rectangle.NO_BORDER);
            footer.setAlignment(Element.ALIGN_RIGHT);
            documento.setFooter(footer);
            
            documento.open();
 
            Font fuenteTitulo = new Font(Font.HELVETICA, 18, Font.BOLD, java.awt.Color.RED);
            Font fuenteSubtitulo = new Font(Font.HELVETICA, 10, Font.ITALIC, java.awt.Color.GRAY);
            Font fuenteCabecera = new Font(Font.HELVETICA, 10, Font.BOLD, java.awt.Color.WHITE);
            Font fuenteCelda = new Font(Font.HELVETICA, 9, Font.NORMAL);
            Font fuenteInfo = new Font(Font.HELVETICA, 9, Font.BOLD);
 
            Paragraph titulo = new Paragraph("SHALOM - REPORTE DE CONTROL LOGÍSTICO", fuenteTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            String fechaActual = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
            Paragraph sub = new Paragraph("Generado el: " + fechaActual + " | Sistema de Gestión de Envíos", fuenteSubtitulo);
            sub.setAlignment(Element.ALIGN_CENTER);
            documento.add(sub);
            
            documento.add(new Paragraph(" "));  
        
            PdfPTable tablaInfo = new PdfPTable(3);
            tablaInfo.setWidthPercentage(100);
            tablaInfo.getDefaultCell().setBorder(Rectangle.NO_BORDER);
            
            tablaInfo.addCell(new Phrase("Total Envíos: " + lista.size(), fuenteInfo));
            tablaInfo.addCell(new Phrase("Operador: Administrador Sistema", fuenteInfo));
            tablaInfo.addCell(new Phrase("Sede Central: Lima, Perú", fuenteInfo));
            documento.add(tablaInfo);
            
            documento.add(new Paragraph(" "));  

   
            PdfPTable tabla = new PdfPTable(7);
            tabla.setWidthPercentage(100);
            tabla.setWidths(new float[]{12f, 18f, 18f, 22f, 8f, 10f, 12f});

            String[] headers = {"TRACKING", "EMISOR", "RECEPTOR", "RUTA (ORIGEN-DEST.)", "PESO", "TOTAL", "ESTADO"};
            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, fuenteCabecera));
                cell.setBackgroundColor(new java.awt.Color(238, 42, 46)); // Rojo Shalom
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setPadding(6);
                tabla.addCell(cell);
            }

            boolean colorAlterno = false;
            for (Pedido p : lista) {
                java.awt.Color colorFila = colorAlterno ? new java.awt.Color(245, 245, 245) : java.awt.Color.WHITE;
                
                tabla.addCell(crearCelda(p.getCodigo_tracking(), fuenteCelda, colorFila));
                tabla.addCell(crearCelda(p.getCliente().getNombre_emisor(), fuenteCelda, colorFila));
                tabla.addCell(crearCelda(p.getCliente().getNombre_receptor(), fuenteCelda, colorFila));
                
                tabla.addCell(crearCelda(p.getOrigen().getNombreSede() + " > " + p.getDestino().getNombreSede(), fuenteCelda, colorFila));
                tabla.addCell(crearCelda(p.getPeso() + " Kg", fuenteCelda, colorFila));
                tabla.addCell(crearCelda("S/ " + String.format("%.2f", p.getCosto()), fuenteCelda, colorFila));
                tabla.addCell(crearCelda(p.getEstado(), fuenteCelda, colorFila));
                
                colorAlterno = !colorAlterno;
            }

            documento.add(tabla);
            
            documento.add(new Paragraph(" "));
            Paragraph firma = new Paragraph("__________________________\nFirma Autorizada", fuenteInfo);
            firma.setAlignment(Element.ALIGN_RIGHT);
            documento.add(firma);

            documento.close();
            out.flush();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static PdfPCell crearCelda(String texto, Font fuente, java.awt.Color color) {
        PdfPCell celda = new PdfPCell(new Phrase(texto, fuente));
        celda.setBackgroundColor(color);
        celda.setPadding(5);
        celda.setBorderColor(java.awt.Color.LIGHT_GRAY);
        return celda;
    }
}