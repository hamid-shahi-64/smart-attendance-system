public class ReportThread extends Thread {

    @Override
    public void run() {

        try {

            for(int i=1; i<=5; i++) {

                System.out.println( "Generating Report..." );

                Thread.sleep(1000);

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }

}