package com.unamba.backend_tareas.controller;

import com.unamba.backend_tareas.model.Reserva;
import com.unamba.backend_tareas.service.ReservaService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.util.List;

// Librería OpenPDF (añade en pom.xml: com.github.librepdf:openpdf)
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {
    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // Listar todas las reservas
    @GetMapping
    public List<Reserva> listar() {
        return reservaService.listar();
    }

    // Registrar nueva reserva con validación
    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Reserva r) {
        if (r.getFechaInicio() == null || r.getFechaFin() == null) {
            return ResponseEntity.badRequest().body("Las fechas son obligatorias");
        }
        if (!r.getFechaInicio().isBefore(r.getFechaFin())) {
            return ResponseEntity.badRequest().body("La fecha de inicio debe ser menor que la fecha de fin");
        }
        Reserva nuevaReserva = reservaService.guardar(r);
        return ResponseEntity.ok(nuevaReserva);
    }

    // Actualizar reserva existente con validación
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Reserva r) {
        if (r.getFechaInicio() == null || r.getFechaFin() == null) {
            return ResponseEntity.badRequest().body("Las fechas son obligatorias");
        }
        if (!r.getFechaInicio().isBefore(r.getFechaFin())) {
            return ResponseEntity.badRequest().body("La fecha de inicio debe ser menor que la fecha de fin");
        }
        r.setIdReserva(id);
        Reserva reservaActualizada = reservaService.guardar(r);
        return ResponseEntity.ok(reservaActualizada);
    }

    // Eliminar reserva por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        reservaService.eliminar(id);
        return ResponseEntity.noContent().build(); // Devuelve 204 No Content
    }

    // Generar comprobante PDF de una reserva
    @GetMapping("/{id}/comprobante")
    public ResponseEntity<byte[]> generarComprobante(@PathVariable Integer id) {
        Reserva reserva = reservaService.buscarPorId(id);
        if (reserva == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            Document document = new Document();
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter.getInstance(document, baos);
            document.open();

            document.add(new Paragraph("HOTEL DESARROLLO DE SOFTWARE II"));
            document.add(new Paragraph("Comprobante de Reserva"));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Huésped: " + reserva.getHuesped().getNombre()));
            document.add(new Paragraph("DNI: " + reserva.getHuesped().getDni()));
            document.add(new Paragraph("Habitación: " + reserva.getHabitacion().getNumero()));
            document.add(new Paragraph("Tipo: " + reserva.getHabitacion().getTipoHabitacion().getNombre()));
            document.add(new Paragraph("Detalle: " + reserva.getHabitacion().getTipoHabitacion().getDescripcion()));
            document.add(new Paragraph("Fecha ingreso: " + reserva.getFechaInicio()));
            document.add(new Paragraph("Fecha salida: " + reserva.getFechaFin()));
            document.add(new Paragraph("Noches: " + reserva.getNoches()));
            document.add(new Paragraph("Precio por noche: " + reserva.getPrecioNoche()));
            document.add(new Paragraph("TOTAL: " + reserva.getTotal()));

            document.close();

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=comprobante_reserva_" + id + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(baos.toByteArray());

        } catch (DocumentException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
