
public class AtCounter
{
   private final String[][] atMat;

    public AtCounter()
    {
        atMat = new String[10][10];
       for (String[] atMat1 : atMat) {
           for (int c = 0; c<atMat[0].length; c++) {
               double decider = Math.random();
               if (decider>0.5) {
                   atMat1[c] = "@";
               } else {
                   atMat1[c] = " ";
               }
           }
       }
    }

    // count total @ in matrix
    public int countTotal() {
        int tot=0;
       for (String[] atMat1 : atMat) {
           for (int c = 0; c<atMat[0].length; c++) {
               if ("@".equals(atMat1[c])) {
                   tot++;
               }
           }
       }
        return tot;
    }

    // count in a row
    public int countRow(int r) {
        if (r<0 || r>=atMat.length) return 0;
        int tot=0;
        for(int c=0;c<atMat[0].length;c++) if ("@".equals(atMat[r][c])) tot++;
        return tot;
    }

    // count in a column
    public int countCol(int c) {
        if (c<0 || c>=atMat[0].length) return 0;
        int tot=0;
       for (String[] atMat1 : atMat) {
           if ("@".equals(atMat1[c])) {
               tot++;
           }
       }
        return tot;
    }

    /*
     *this method will return all values in the matrix
     *this method should return a view of the matrix
     *that looks like a matrix
     */
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        for(int r=0;r<atMat.length;r++){
            for(int c=0;c<atMat[0].length;c++){
                sb.append(atMat[r][c]);
                if (c<atMat[0].length-1) sb.append(" ");
            }
            if (r<atMat.length-1) sb.append("\n");
        }
        return sb.toString();
    }
}
