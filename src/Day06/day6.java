package Day06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/*
7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3

4--9--2
|  |  |
1--6--5
|  |  |
3--8--7

performing bfs from 4 corners simultaneously they will meet at the center at the same time.
if the size of square is odd we get one center if not 4 centers in the wording of the question it doesnt mention anything like it so it must have one center.

The light with ID 1 goes at coordinates 47,30.
The light with ID 2 goes at coordinates 29,59.
The light with ID 3 goes at coordinates 56,35.

11,20
10,22
12,20
 */
public class day6 {
    static void main() throws IOException {
        List<String> list = Files.readAllLines(Path.of("src/Day06/input.txt"));
        HashMap<Integer,List<Integer>> grid = new HashMap<>();

        for(String s : list){
            int key = Integer.parseInt(s.substring(0,s.indexOf('-')));
            String[] values = s.substring(s.indexOf('-')+1).split(",");
            grid.putIfAbsent(key,new ArrayList<>());
            for(String value : values){
                int v = Integer.parseInt(value);
                grid.putIfAbsent(v,new ArrayList<>());
                // creating a symmetric graph since all edges are not given in input
                grid.get(key).add(v);
                grid.get(v).add(key);
            }
        }

        // finding the corners of the grid
        List<Integer> corners = findCorners(grid);
        // finding center from bfs on four corners
        int center = findCenter(grid,corners);
        System.out.println("center = " + center);

        // part 2
        // id - 2026
        // since we the graph is a grid we can use manhattan distance to find the coordinates of the given point
        // find distance of point from 1,2,3
        int node = 2026;
        int dist1 = findDistance(grid,1,node);
        int dist2 = findDistance(grid,2,node);
        int dist3 = findDistance(grid,3,node);
        int x = 0;
        int y = 0;
        for(int i = 0;i<1000;i++){
            for(int j = 0;j<1000;j++){
                if((Math.abs(i-47)+Math.abs(j-30) == dist1) && (Math.abs(i-29)+Math.abs(j-59) == dist2) && (Math.abs(i-56)+Math.abs(j-35) == dist3)){
                    x = i;
                    y = j;
//                    System.out.println(x + " "+ y);
                }
            }
        }

    }
    static int findDistance(HashMap<Integer,List<Integer>> grid,int start,int end){
        // bfs starts from 'start' and ends when we reach 'end'
        Queue<Integer> que = new LinkedList<>();
        HashMap<Integer,Integer> dist = new HashMap<>();
        que.add(start);
        dist.put(start,0);
        while(!que.isEmpty()){
            int curr = que.poll();
            int curr_dist = dist.get(curr);
            for (int neighbour : grid.get(curr)){
                if(!dist.containsKey(neighbour)){
                    que.add(neighbour);
                    dist.put(neighbour,curr_dist+1);
                    if(neighbour == end){
                        return dist.get(neighbour);
                    }
                }
            }
        }
        return -1;
    }
    static int findCenter(HashMap<Integer,List<Integer>> grid,List<Integer> corners){
        Queue<Integer> que = new LinkedList<>();
        HashMap<Integer,Integer> dist = new HashMap<>();
        // putting all four corners into queue
        for(int c : corners){
            que.add(c);
            dist.put(c,0);// corners have a distance of '0'
        }
        int max_dist = 0;// when we reach the center of the graph it's going to be max
        //bfs
        while(!que.isEmpty()){
            int curr = que.poll();
            int curr_dist = dist.get(curr);
            for(int neighbour : grid.get(curr)){
                if(!dist.containsKey(neighbour)){
                    // new neighbour
                    que.add(neighbour);
                    int new_dist = curr_dist + 1;
                    dist.put(neighbour,new_dist);
                    max_dist = Math.max(max_dist,new_dist);
                }
            }
        }
        for(int key : dist.keySet()){
            if(dist.get(key) == max_dist){
                return key;
            }
        }
        return -1;
    }
    static List<Integer> findCorners(HashMap<Integer,List<Integer>> grid){
        List<Integer> corners = new ArrayList<>();
        for(int key : grid.keySet()){
            if(grid.get(key).size() == 2){
                corners.add(key);
            }
        }
        return corners;
    }
}