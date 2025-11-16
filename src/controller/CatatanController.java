package controller;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Catatan;
import model.CatatanDAO;

public class CatatanController {

    private CatatanDAO dao = new CatatanDAO();

    // LOAD TABLE
    public void loadTable(JTable table) {
        String[] kolom = {"ID", "Judul", "Tanggal"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);

        List<Catatan> data = dao.getAll();

        for (Catatan c : data) {
            Object[] row = {
                c.getId(),
                c.getJudul(),
                c.getTanggal()
            };
            model.addRow(row);
        }

        table.setModel(model);
    }

    // GET SELECTED CATATAN
    public Catatan getSelected(JTable table) {

        int row = table.getSelectedRow();
        if (row == -1) {
            return null;
        }

        int id = Integer.parseInt(table.getValueAt(row, 0).toString());
        String judul = table.getValueAt(row, 1).toString();
        String tanggal = table.getValueAt(row, 2).toString();

        List<Catatan> list = dao.getAll();
        for (Catatan c : list) {
            if (c.getId() == id) {
                return c;
            }
        }

        return null;
    }

    // INSERT
    public void insert(Catatan c) {
        dao.insert(c);
    }


    // UPDATE
    public void update(Catatan c) {
        dao.update(c);
    }

    // DELETE
    public void delete(int id) {
        dao.delete(id);
    }
    public java.util.List<Catatan> getAll() {
        return dao.getAll();
    }
}
