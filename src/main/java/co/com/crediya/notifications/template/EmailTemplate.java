package co.com.crediya.notifications.template;

import co.com.crediya.notifications.model.ApplicationNotification;
import java.text.NumberFormat;
import java.util.Locale;

public class EmailTemplate {

    public String buildStatusEmail(ApplicationNotification notification) {
        String status = notification.getStatus();
        String statusColor = "APPROVED".equals(status) ? "#28a745" : "#dc3545";
        String statusText = "APPROVED".equals(status) ? "APROBADA" : "RECHAZADA";

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        String formattedAmount = currencyFormat.format(notification.getAmount());

        return String.format("""
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="UTF-8">
                <title>Decisión de Crédito</title>
            </head>
            <body style="font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto; padding: 20px;">
                <div style="background-color: #f8f9fa; padding: 30px; border-radius: 10px;">
                    <h1 style="color: #333; text-align: center;">CrediYa</h1>
                    
                    <div style="background-color: white; padding: 30px; border-radius: 8px; margin: 20px 0;">
                        <h2 style="color: %s; text-align: center;">Solicitud %s</h2>
                        
                        <p>Estimado/a %s,</p>
                        
                        <p>Le informamos que su solicitud de crédito ha sido <strong style="color: %s;">%s</strong>.</p>
                        
                        <div style="background-color: #f8f9fa; padding: 20px; border-radius: 5px; margin: 20px 0;">
                            <h3>Detalles de la solicitud:</h3>
                            <ul style="list-style: none; padding: 0;">
                                <li><strong>Número de solicitud:</strong> %d</li>
                                <li><strong>Monto solicitado:</strong> %s</li>
                                <li><strong>Plazo:</strong> %d meses</li>
                                <li><strong>Estado:</strong> <span style="color: %s;">%s</span></li>
                            </ul>
                        </div>
                        
                        %s
                        
                        <p>Gracias por confiar en CrediYa.</p>
                        
                        <p>Atentamente,<br>
                        <strong>Equipo CrediYa</strong></p>
                    </div>
                    
                    <p style="text-align: center; color: #666; font-size: 12px;">
                        Este es un correo automático, por favor no responda.
                    </p>
                </div>
            </body>
            </html>
            """,
                statusColor, statusText,
                notification.getUserName(),
                statusColor, statusText,
                notification.getApplicationId(), formattedAmount, notification.getTerm(), statusColor, statusText,
                buildAdditionalContent(status)
        );
    }

    private String buildAdditionalContent(String status) {
        if ("APPROVED".equals(status)) {
            return """
                <div style="background-color: #d4edda; border: 1px solid #c3e6cb; padding: 15px; border-radius: 5px; margin: 20px 0;">
                    <p style="margin: 0; color: #155724;">
                        <strong>¡Felicitaciones!</strong> En breve nos comunicaremos con usted para coordinar el desembolso.
                    </p>
                </div>
                """;
        } else {
            return """
                <div style="background-color: #f8d7da; border: 1px solid #f5c6cb; padding: 15px; border-radius: 5px; margin: 20px 0;">
                    <p style="margin: 0; color: #721c24;">
                        Lamentamos informarle que su solicitud no cumple con nuestros criterios actuales. 
                        Puede intentar nuevamente en el futuro.
                    </p>
                </div>
                """;
        }
    }
}