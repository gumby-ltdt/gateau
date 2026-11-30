
import Connectionz.Connectionz;

import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;

import com.itextpdf.text.pdf.CMYKColor;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */

/**
 *
 * @author gumby
 */
public class jFrameListRecus extends javax.swing.JInternalFrame {

    /**
     * Creates new form jFrameListRecus
     */
    String Nom;
    String Num;
    
    Connection con;
    PreparedStatement pst;
    ResultSet rs;
    String Query;
    
    
    public void SetNamee(String Nnom, String Nnum)
    {
        Num = Nnum;
        Nom = Nnom;
    }
    
    public jFrameListRecus() {
        initComponents();
        
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "#","Nom", "Adresse", "Tel","Courriel", "Montant", "Anonyme", "Reçu"
            }){
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

        });
//        DefaultTableModel tblModel = null;
        jTable1.removeAll();
        
        TableColumnModel columnModel = jTable1.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(0).setMaxWidth(60);
        columnModel.getColumn(1).setPreferredWidth(150);
        columnModel.getColumn(1).setMaxWidth(500);
        columnModel.getColumn(2).setPreferredWidth(250);
        columnModel.getColumn(2).setMaxWidth(500);
        columnModel.getColumn(3).setPreferredWidth(60);
        columnModel.getColumn(3).setMaxWidth(100);
        columnModel.getColumn(4).setPreferredWidth(150);
        columnModel.getColumn(4).setMaxWidth(300);
        columnModel.getColumn(5).setPreferredWidth(60);
        columnModel.getColumn(5).setMaxWidth(100);
        columnModel.getColumn(6).setPreferredWidth(60);
        columnModel.getColumn(6).setMaxWidth(100);
        columnModel.getColumn(7).setPreferredWidth(60);
        columnModel.getColumn(7).setMaxWidth(100);
        
        try{
            con = Connectionz.getConnection();
            String Query1 = "select count(numero) as nb from dons where don = 1 and verifieduser>0 and recu=1";
            Query = "Select numero, prenom, nom, montant, tel, anonyme, recu, adresse, email from dons where don = 1 and verifieduser>0 and recu = 1 order by nom, prenom";
            pst = con.prepareStatement(Query1);
            rs = pst.executeQuery(Query1);
            rs.next();
            int Qte = Integer.valueOf(rs.getString("nb"));

            jTable1.setPreferredSize(new java.awt.Dimension(jTable1.getWidth(), (Qte*25)));
            
            pst = con.prepareStatement(Query);
            rs = pst.executeQuery();
            
            
            while(rs.next()){
                DefaultTableModel tblModel;
                String Numero = rs.getString("numero");
             
                String NNom = rs.getString("nom")+" "+rs.getString("prenom");
                String NAdresse = rs.getString("adresse");
                String NEmail = rs.getString("email");
                String NMontant = rs.getString("montant");
                String NTel = rs.getString("tel");
                String NAnon = rs.getString("anonyme");
                String NRecu = rs.getString("recu");
                
                String TblData[] = {Numero, NNom, NAdresse, NTel, NEmail, NMontant, NAnon, NRecu};
                tblModel = (DefaultTableModel)jTable1.getModel();
                tblModel.addRow(TblData);
                jTable1.setModel(tblModel);
            }
            con.close();
            pst.close();
            rs.close();
        } catch(SQLException Ex) {
         System.out.println(Ex);
        }
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        ButtonPDF = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Liste des reçus à émettre");

        jButton1.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton1.setText("Actualiser");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton2.setText("Imprimer");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton3.setText("Quitter");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        ButtonPDF.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        ButtonPDF.setText("PDF");
        ButtonPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonPDFActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ButtonPDF, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton2)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(18, 18, 18)
                .addComponent(jButton3)
                .addGap(18, 18, 18)
                .addComponent(ButtonPDF)
                .addContainerGap(149, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTable1.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTable1.setRowHeight(25);
        jTable1.setShowGrid(true);
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1120, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 606, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        try {
            jTable1.print(JTable.PrintMode.FIT_WIDTH);
        } catch (PrinterException ex) {
            Logger.getLogger(jFrameListRecus.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "#","Nom", "Adresse", "Tel","Courriel", "Montant", "Anonyme", "Reçu"
            }){
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

        });
//        DefaultTableModel tblModel = null;
        jTable1.removeAll();
        
        TableColumnModel columnModel = jTable1.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(0).setMaxWidth(60);
        columnModel.getColumn(1).setPreferredWidth(150);
        columnModel.getColumn(1).setMaxWidth(500);
        columnModel.getColumn(2).setPreferredWidth(250);
        columnModel.getColumn(2).setMaxWidth(500);
        columnModel.getColumn(3).setPreferredWidth(60);
        columnModel.getColumn(3).setMaxWidth(100);
        columnModel.getColumn(4).setPreferredWidth(150);
        columnModel.getColumn(4).setMaxWidth(300);
        columnModel.getColumn(5).setPreferredWidth(60);
        columnModel.getColumn(5).setMaxWidth(100);
        columnModel.getColumn(6).setPreferredWidth(60);
        columnModel.getColumn(6).setMaxWidth(100);
        columnModel.getColumn(7).setPreferredWidth(60);
        columnModel.getColumn(7).setMaxWidth(100);
        
        try{
            con = Connectionz.getConnection();
            String Query1 = "select count(numero) as nb from dons where don = 1 and verifieduser>0 and recu=1";
            Query = "Select numero, prenom, nom, montant, tel, anonyme, recu, adresse, email from dons where don = 1 and verifieduser>0 and recu=1 order by nom, prenom";
            pst = con.prepareStatement(Query1);
            rs = pst.executeQuery(Query1);
            rs.next();
            int Qte = Integer.valueOf(rs.getString("nb"));

            jTable1.setPreferredSize(new java.awt.Dimension(jTable1.getWidth(), (Qte*25)));
            
            pst = con.prepareStatement(Query);
            rs = pst.executeQuery();
            
            
            while(rs.next()){
                DefaultTableModel tblModel;
                String Numero = rs.getString("numero");
             
                String NNom = rs.getString("nom")+" "+rs.getString("prenom");
                String NAdresse = rs.getString("adresse");
                String NEmail = rs.getString("email");
                String NMontant = rs.getString("montant");
                String NTel = rs.getString("tel");
                String NAnon = rs.getString("anonyme");
                String NRecu = rs.getString("recu");
                
                String TblData[] = {Numero, NNom, NAdresse, NTel, NEmail, NMontant, NAnon, NRecu};
                tblModel = (DefaultTableModel)jTable1.getModel();
                tblModel.addRow(TblData);
                jTable1.setModel(tblModel);
            }
            con.close();
            pst.close();
            rs.close();
        } catch(SQLException Ex) {
         System.out.println(Ex);
        }
        
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void ButtonPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonPDFActionPerformed
        // TODO add your handling code here:
        try{    
            
            con = Connectionz.getConnection();
            String Query1 = "select count(numero) as nb, SUM(montant) as total from dons where don = 1 and verifieduser>0 and recu=1";
            Query = "Select numero, prenom, nom, montant, tel, anonyme, recu, adresse, email from dons where don = 1 and verifieduser>0 and recu=1 order by numero";
            pst = con.prepareStatement(Query1);
            rs = pst.executeQuery(Query1);
            rs.next();
            int Qte = Integer.valueOf(rs.getString("nb"));
            String Total = rs.getString("total");
            
            pst = con.prepareStatement(Query);
            rs = pst.executeQuery();
            
            if(Qte > 0){
                Document document = new Document(PageSize.LEGAL.rotate());
                PdfWriter.getInstance(document, new FileOutputStream("ListeRecus.pdf"));
                document.open();
                document.addAuthor("Gilles Lévesque");
                document.addCreationDate();
                document.addTitle("Liste des reçus à émettre");
            
                Font TITRE = FontFactory.getFont(FontFactory.COURIER, 18, Font.BOLD, new CMYKColor(255,255,255,0));

                int page = 1;
                Paragraph p = new Paragraph("Liste des reçus à émettre (page "+page+")",TITRE);
                p.setAlignment(Element.ALIGN_CENTER);
                document.add(p);

                Font FNOM = FontFactory.getFont(FontFactory.COURIER, 12, Font.BOLD, new CMYKColor(255,255,255,0));
                Font FRESTE = FontFactory.getFont(FontFactory.COURIER, 12, Font.NORMAL, new CMYKColor(255,255,255,0));

                PdfPTable table = new PdfPTable(5); // 2 columns.
                table.setWidthPercentage(100); //Width 100%
                table.setSpacingBefore(10f); //Space before table
                table.setSpacingAfter(0f); //Space after table
 
        //Set Column widths
                float[] columnWidths = {22,39,19,13,7};
                table.setWidths(columnWidths);
                
                PdfPCell cell1;
                PdfPCell cell2;
                PdfPCell cell3;
                PdfPCell cell4;
                PdfPCell cell5;
                
                int i = 0;
                while(rs.next()){
                   
                    
                    cell1 = new PdfPCell(new Paragraph(rs.getString("prenom")+" "+rs.getString("nom"),FNOM));
                    cell2 = new PdfPCell(new Paragraph(rs.getString("adresse"),FRESTE));
                    cell3 = new PdfPCell(new Paragraph(rs.getString("email"),FRESTE));
                    cell4 = new PdfPCell(new Paragraph(rs.getString("tel"),FRESTE));
                    cell5 = new PdfPCell(new Paragraph(rs.getString("montant")+"$",FRESTE));
                    
                    cell1.setPaddingLeft(10);
                    cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
                    cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    
                    cell2.setPaddingLeft(10);
                    cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
                    cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    
                    cell3.setPaddingLeft(10);
                    cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
                    cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);

                    cell4.setPaddingLeft(10);
                    cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
                    cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    
                    cell5.setPaddingLeft(10);
                    cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
                    cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    
                    if(i%2==0){
                        cell1.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        cell2.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        cell3.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        cell4.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        cell5.setBackgroundColor(BaseColor.LIGHT_GRAY);
                    } else {
                        cell1.setBackgroundColor(BaseColor.WHITE);
                        cell2.setBackgroundColor(BaseColor.WHITE);
                        cell3.setBackgroundColor(BaseColor.WHITE);
                        cell4.setBackgroundColor(BaseColor.WHITE);
                        cell5.setBackgroundColor(BaseColor.WHITE);
                    }

                    table.addCell(cell1);
                    table.addCell(cell2);
                    table.addCell(cell3);
                    table.addCell(cell4);
                    table.addCell(cell5);
                   
                    i++;
                  
                    if(i%25 == 0){
                        document.add(table);
                        document.newPage();
                        page++;
                        p = new Paragraph("Liste des dons (page "+page+")",TITRE);
                        p.setAlignment(Element.ALIGN_CENTER);
                        document.add(p);
                        
                        table = new PdfPTable(5); // 2 columns.
                        table.setWidthPercentage(100); //Width 100%
                        table.setSpacingBefore(10f); //Space before table
                        table.setSpacingAfter(0f); //Space after table
 
                        table.setWidths(columnWidths);
                        
                    }
                }
                document.add(table);
                
                PdfPTable table1 = new PdfPTable(2); // 2 columns.
                table1.setTotalWidth(200); //Width 100%
                table1.setSpacingBefore(0f); //Space before table
                table1.setSpacingAfter(0f); //Space after table
                table1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                float[] columnWidths2 = {100, 100};
                table1.setWidths(columnWidths2);
                table1.setLockedWidth(true);
                
                cell1 = new PdfPCell(new Paragraph("TOTAL",FNOM));
                cell2 = new PdfPCell(new Paragraph(Total+"$",FNOM));
                    
                cell1.setPaddingLeft(10);
                cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
                cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    
                cell2.setPaddingLeft(10);
                cell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cell1.setBackgroundColor(BaseColor.WHITE);
                cell2.setBackgroundColor(BaseColor.WHITE);
                table1.addCell(cell1);
                table1.addCell(cell2);
                document.add(table1);
                
                document.close();
            }
            con.close();
            pst.close();
            rs.close();

        } catch(DocumentException | FileNotFoundException | SQLException Ex){
            System.out.println(Ex);
        }

        
    }//GEN-LAST:event_ButtonPDFActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonPDF;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
