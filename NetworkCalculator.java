/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package network.calculator;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class NetworkCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        int choice;
        do {
        System.out.println("-------------------------Welcome to the CCNA Network Calculator-------------------------");
        System.out.println("Here is the menu below:");
        System.out.println("""
                           1.Validate IPv4 Address
                           2. CIDR to Subnet Mask
                           3. Calculate Network Address
                           4. Calculate Broadcast Address
                           5. Calculate Host Range
                           6. Calculate Number of Hosts
                           7. Exit""");
        choice  = input.nextInt();
        input.nextLine();
            switch (choice) {
                case 1 ->                     {
                        System.out.println("Insert the address you would like to validate below:");
                        String address = input.nextLine();
                        boolean valid = validateAddress(address);
                        if(valid == true)
                        {
                            System.out.println("This address: "+address+"\nValid: True");
                        }
                        else
                        {
                            System.out.println("This address: "+address+"\nValid: False");
                        }
                        
                    }
                case 2 ->                     {
                        System.out.println("Insert the CIDR you would like to convert below:");
                        int cidr = input.nextInt();
                        input.nextLine();
                        String subnet = subnet( cidr);
                        System.out.println("This is your subnet mask "+subnet);
                    }
                case 3 ->                     {
                        System.out.println("Insert the address you would like to calculate network address:");
                        String address = input.nextLine();
                        System.out.println("Insert the CIDR the network:");
                        int cidr = input.nextInt();
                        input.nextLine();
                        String network = calculateNetworkAddress(address,cidr);
                        System.out.println("The network address is " + network);
                    }
                case 4 ->                     {
                        System.out.println("Insert the address you would like to calculate broadcast address:");
                        String address = input.nextLine();
                        System.out.println("Insert the CIDR for the address:");
                        int cidr = input.nextInt();
                        input.nextLine();
                        String broadcast = calculateBroadcastAddress( address, cidr);
                        System.out.println("The broadcast address is "+broadcast);
                    }
                case 5 ->                     {
                        System.out.println("Insert the address you would like to calculate the number of host range:");
                        String address = input.nextLine();
                        System.out.println("Insert the CIDR to calculate the number host range:");
                        int cidr = input.nextInt();
                        input.nextLine();
                        String range = calculateHostRange(address, cidr);
                        System.out.println("The host range of the network is "+range);
                    }
                case 6 ->                     {
                        System.out.println("Insert the CIDR you would like to calculate number of hosts:");
                        int cidr = input.nextInt();
                        input.nextLine();
                        long host = calculateNumberOfHosts(cidr);
                        System.out.println("The number of hosts is " + host);
                    }
                case 7 -> System.out.println("Thank you for using the application.");
                default -> System.out.println("Invalid choice the option does not exist");
            }
        }while (choice !=7)
        ;
    }
    
    public static boolean validateAddress(String address)
    {
       String[] parts = address.split("\\.",-1);
       if(parts.length != 4)
       {
           return false;
       }
       for(int i = 0; i < 4; i++)
       {
           try
           {
               if(!parts[i].matches("\\d+"))
               {
                    return false;
               }
               int number = Integer.parseInt(parts[i]);
               if(number < 0 || number > 255)
               {
                   return false;
               }
           }
           catch (NumberFormatException ex)
           {
               return false;
           }
       }
       return true;
    }
    public static String subnet(int cidr)
    {
        if(cidr < 0 || cidr > 32)
        {
            return "Invalid cidr!!";
        }
        int[] values = {0,128,192,224,240,248,252,254,255};
        String mask = "";
        for (int i = 0; i < 4; i++)
        {
            if(cidr >= 8)
            {
                mask = mask + 255;
                cidr = cidr - 8;
            }
            else
            {
                mask = mask + values[cidr];
                cidr = 0;
            }
            if(i < 3)
            {
                mask = mask + ".";
            }
        }
        return mask;
    }
    
    public static String calculateNetworkAddress(String address,int cidr)
    {
        if(!validateAddress(address))
        {
            return "Invalid address";
        }
        String[] IP = address.split("\\.");
        String subnet_mask = subnet(cidr);
        if (subnet_mask.equalsIgnoreCase("Invalid cidr!!"))
        {
            return "Invalid cidr";
        }
        String[] maskParts = subnet_mask.split("\\.");
        int[] calculatedAddress = new int[4];
        for(int i = 0; i < IP.length;i++)
        {
            int ip = Integer.parseInt(IP[i]);
            int mask = Integer.parseInt(maskParts[i]);
            int result = ip & mask;
            calculatedAddress[i] = result;
        }
        String calNetworkAddress = calculatedAddress[0] + "." + calculatedAddress[1] + "." + calculatedAddress[2] + "." + calculatedAddress[3];
        return calNetworkAddress;
    }
    public static String calculateBroadcastAddress(String address, int cidr)
    {
        if(!validateAddress(address))
        {
            return "Invalid address";
        }
        String[] IP = address.split("\\.");
        String subnet_mask = subnet(cidr);
        if(subnet_mask.equalsIgnoreCase("Invalid cidr!!"))
        {
            return "Invalid cidr";
        }
        String[] maskParts = subnet_mask.split("\\.");
        int[] calculateBroadcastAddress = new int [4];
        for(int i = 0; i < IP.length;i++)
        {
            int ip = Integer.parseInt(IP[i]);
            int mask = Integer.parseInt(maskParts[i]);
            int wildcard = 255 - mask;
            int result = ip | wildcard;
            calculateBroadcastAddress[i] = result;
        }
        return calculateBroadcastAddress[0] + "."+calculateBroadcastAddress[1] + "."+calculateBroadcastAddress[2] + "."+calculateBroadcastAddress[3];
    }
    public static long ipToLong(String address)
    {
        String[] parts = address.split("\\.");
        int a = Integer.parseInt(parts[0]);
        int b = Integer.parseInt(parts[1]);
        int c = Integer.parseInt(parts[2]);
        int d = Integer.parseInt(parts[3]);
        
        long result = (long) (a * Math.pow(256, 3) + b *Math.pow(256, 2) + c * 256 + d);
        return result;
    }
    public static String longToIp(long address)
    {
        long a = address / 16777216;
        address = address % 16777216;
        long b = address / 65536;
        address = address % 65536;
        long c = address / 256;
        long d = address % 256;
        
        return a + "." + b + "." + c + "." + d;
    }
    public static String calculateHostRange(String address,int cidr)
    {
        if(!validateAddress(address))
        {
            return "Invalid address";
        }
        if(cidr < 0 || cidr > 30)
        {
            return "Use a CIDR from 0 to 30";
        }
        String networkAddress = calculateNetworkAddress(address,cidr);
        String broadcastAddress = calculateBroadcastAddress(address,cidr);
            long network = ipToLong(networkAddress);
            long broadcast = ipToLong(broadcastAddress);
            long first = network + 1;
            long last = broadcast - 1;
        String firstHost = longToIp(first);
        String lastHost = longToIp(last);
        return "Network: " + calculateNetworkAddress(address,cidr) + "\nBroadcast: " + calculateBroadcastAddress(address,cidr) + "\nFirst host: " + firstHost + "\nLast host: " + lastHost;
    }
    
    public static long calculateNumberOfHosts(int cidr)
    {
        if(cidr < 0 || cidr > 30)
        {
            return 0;
        }
        long total = (long) Math.pow(2, 32 - cidr);
        total = total - 2;
        return total;
    }
}
