import java.util.*;

class Transaction {
    String id;
    double fee;
    String time;

    Transaction(String id,double fee,String time){
        this.id=id;
        this.fee=fee;
        this.time=time;
    }
}

class Client{
    String name;
    int riskScore;
    double balance;

    Client(String name,int riskScore,double balance){
        this.name=name;
        this.riskScore=riskScore;
        this.balance=balance;
    }
}

class Trade{
    String id;
    int volume;

    Trade(String id,int volume){
        this.id=id;
        this.volume=volume;
    }
}

class Asset{
    String name;
    int returnRate;

    Asset(String name,int returnRate){
        this.name=name;
        this.returnRate=returnRate;
    }
}

public class Main {

    public static void main(String[] args){

        // Problem 1

        ArrayList<Transaction> list=new ArrayList<>();

        list.add(new Transaction("T1",10.5,"10:00"));
        list.add(new Transaction("T2",25.0,"09:30"));
        list.add(new Transaction("T3",5.0,"10:15"));
        list.add(new Transaction("T4",60.0,"11:00"));

        bubbleSort(list);

        System.out.println("Bubble Sort Result:");

        for(Transaction t:list)
            System.out.println(t.id+" "+t.fee);

        insertionSort(list);

        System.out.println("Insertion Sort Result:");

        for(Transaction t:list)
            System.out.println(t.id+" "+t.fee);

        System.out.println("High fee transactions:");

        for(Transaction t:list)
            if(t.fee>50)
                System.out.println(t.id+" "+t.fee);

        // Problem 2

        ArrayList<Client> clients=new ArrayList<>();

        clients.add(new Client("ClientA",20,5000));
        clients.add(new Client("ClientB",50,7000));
        clients.add(new Client("ClientC",80,3000));

        bubbleSortClients(clients);

        System.out.println("Client Risk Ascending:");

        for(Client c:clients)
            System.out.println(c.name+" "+c.riskScore);

        insertionSortClients(clients);

        System.out.println("Client Risk Descending:");

        for(Client c:clients)
            System.out.println(c.name+" "+c.riskScore);

        System.out.println("Highest Risk Client:");
        System.out.println(clients.get(0).name);

        // Problem 3

        ArrayList<Trade> trades=new ArrayList<>();

        trades.add(new Trade("Trade1",500));
        trades.add(new Trade("Trade2",100));
        trades.add(new Trade("Trade3",300));

        mergeSortTrades(trades,0,trades.size()-1);

        System.out.println("Trades Ascending:");

        for(Trade t:trades)
            System.out.println(t.id+" "+t.volume);

        quickSortTrades(trades,0,trades.size()-1);

        System.out.println("Trades Descending:");

        for(Trade t:trades)
            System.out.println(t.id+" "+t.volume);

        int total=0;

        for(Trade t:trades)
            total+=t.volume;

        System.out.println("Total Volume: "+total);

        // Problem 4

        ArrayList<Asset> assets=new ArrayList<>();

        assets.add(new Asset("AAPL",12));
        assets.add(new Asset("TSLA",8));
        assets.add(new Asset("GOOG",15));

        mergeSortAssets(assets,0,assets.size()-1);

        System.out.println("Assets Ascending:");

        for(Asset a:assets)
            System.out.println(a.name+" "+a.returnRate);

        quickSortAssets(assets,0,assets.size()-1);

        System.out.println("Assets Descending:");

        for(Asset a:assets)
            System.out.println(a.name+" "+a.returnRate);

        // Problem 5

        String accounts[]={"accB","accA","accB","accC"};

        System.out.println("Linear Search:");
        linearSearch(accounts,"accB");

        Arrays.sort(accounts);

        System.out.println("Binary Search:");
        binarySearch(accounts,"accB");

        // Problem 6

        int risks[]={10,25,50,100};

        System.out.println("Floor & Ceiling:");
        findFloorCeiling(risks,30);

    }

    // Problem 1

    static void bubbleSort(ArrayList<Transaction> list){

        for(int i=0;i<list.size()-1;i++)
            for(int j=0;j<list.size()-i-1;j++)
                if(list.get(j).fee>list.get(j+1).fee){

                    Transaction temp=list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);

                }
    }

    static void insertionSort(ArrayList<Transaction> list){

        for(int i=1;i<list.size();i++){

            Transaction key=list.get(i);
            int j=i-1;

            while(j>=0 && list.get(j).fee>key.fee){

                list.set(j+1,list.get(j));
                j--;

            }

            list.set(j+1,key);
        }
    }

    // Problem 2

    static void bubbleSortClients(ArrayList<Client> clients){

        for(int i=0;i<clients.size()-1;i++)
            for(int j=0;j<clients.size()-i-1;j++)
                if(clients.get(j).riskScore>
                        clients.get(j+1).riskScore){

                    Client temp=clients.get(j);
                    clients.set(j,clients.get(j+1));
                    clients.set(j+1,temp);

                }
    }

    static void insertionSortClients(ArrayList<Client> clients){

        for(int i=1;i<clients.size();i++){

            Client key=clients.get(i);
            int j=i-1;

            while(j>=0 && clients.get(j).riskScore<key.riskScore){

                clients.set(j+1,clients.get(j));
                j--;

            }

            clients.set(j+1,key);
        }
    }

    // Problem 3

    static void mergeSortTrades(ArrayList<Trade> arr,int l,int r){

        if(l<r){

            int m=(l+r)/2;

            mergeSortTrades(arr,l,m);
            mergeSortTrades(arr,m+1,r);

            mergeTrades(arr,l,m,r);

        }
    }

    static void mergeTrades(ArrayList<Trade> arr,int l,int m,int r){

        ArrayList<Trade> temp=new ArrayList<>();

        int i=l;
        int j=m+1;

        while(i<=m && j<=r){

            if(arr.get(i).volume<=arr.get(j).volume)
                temp.add(arr.get(i++));
            else
                temp.add(arr.get(j++));

        }

        while(i<=m)
            temp.add(arr.get(i++));

        while(j<=r)
            temp.add(arr.get(j++));

        for(int k=0;k<temp.size();k++)
            arr.set(l+k,temp.get(k));

    }

    static void quickSortTrades(ArrayList<Trade> arr,int low,int high){

        if(low<high){

            int pi=partitionTrades(arr,low,high);

            quickSortTrades(arr,low,pi-1);
            quickSortTrades(arr,pi+1,high);

        }
    }

    static int partitionTrades(ArrayList<Trade> arr,int low,int high){

        int pivot=arr.get(high).volume;
        int i=low-1;

        for(int j=low;j<high;j++)
            if(arr.get(j).volume>pivot){

                i++;

                Trade temp=arr.get(i);
                arr.set(i,arr.get(j));
                arr.set(j,temp);

            }

        Trade temp=arr.get(i+1);
        arr.set(i+1,arr.get(high));
        arr.set(high,temp);

        return i+1;
    }

    // Problem 4

    static void mergeSortAssets(ArrayList<Asset> arr,int l,int r){

        if(l<r){

            int m=(l+r)/2;

            mergeSortAssets(arr,l,m);
            mergeSortAssets(arr,m+1,r);

            mergeAssets(arr,l,m,r);

        }
    }

    static void mergeAssets(ArrayList<Asset> arr,int l,int m,int r){

        ArrayList<Asset> temp=new ArrayList<>();

        int i=l;
        int j=m+1;

        while(i<=m && j<=r){

            if(arr.get(i).returnRate<=arr.get(j).returnRate)
                temp.add(arr.get(i++));
            else
                temp.add(arr.get(j++));

        }

        while(i<=m)
            temp.add(arr.get(i++));

        while(j<=r)
            temp.add(arr.get(j++));

        for(int k=0;k<temp.size();k++)
            arr.set(l+k,temp.get(k));

    }

    static void quickSortAssets(ArrayList<Asset> arr,int low,int high){

        if(low<high){

            int pi=partitionAssets(arr,low,high);

            quickSortAssets(arr,low,pi-1);
            quickSortAssets(arr,pi+1,high);

        }
    }

    static int partitionAssets(ArrayList<Asset> arr,int low,int high){

        int pivot=arr.get(high).returnRate;
        int i=low-1;

        for(int j=low;j<high;j++)
            if(arr.get(j).returnRate>pivot){

                i++;

                Asset temp=arr.get(i);
                arr.set(i,arr.get(j));
                arr.set(j,temp);

            }

        Asset temp=arr.get(i+1);
        arr.set(i+1,arr.get(high));
        arr.set(high,temp);

        return i+1;
    }

    // Problem 5

    static void linearSearch(String arr[],String target){

        for(int i=0;i<arr.length;i++)
            if(arr[i].equals(target)){

                System.out.println("Found at "+i);
                return;

            }

        System.out.println("Not found");

    }

    static void binarySearch(String arr[],String target){

        int low=0;
        int high=arr.length-1;

        while(low<=high){

            int mid=(low+high)/2;

            if(arr[mid].equals(target)){

                System.out.println("Found at "+mid);
                return;

            }
            else if(arr[mid].compareTo(target)<0)
                low=mid+1;
            else
                high=mid-1;

        }

        System.out.println("Not found");

    }

    // Problem 6

    static void findFloorCeiling(int arr[],int target){

        int floor=-1;
        int ceiling=-1;

        for(int i=0;i<arr.length;i++){

            if(arr[i]<=target)
                floor=arr[i];

            if(arr[i]>=target){

                ceiling=arr[i];
                break;

            }

        }

        System.out.println("Floor "+floor);
        System.out.println("Ceiling "+ceiling);

    }

}