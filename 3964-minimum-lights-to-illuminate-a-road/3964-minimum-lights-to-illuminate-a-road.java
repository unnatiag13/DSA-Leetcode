class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] visible = new boolean[n];
        for(int i = 0; i < n; i++) {
            int v = lights[i];
            if(v == 0) continue;
            visible[i] = true;
            for(int l = 1; i-l >= Math.max(0,i-v); l++) {
                if(lights[i-l] >= v) break;
                visible[i-l] = true;
            }
            for(int r = 1; i+r <= Math.min(n-1, i+v); r++) {
                if(lights[i+r] >= v) break;
                visible[i+r] = true; 
            }
        }

        int r = 0;
        for(int i = 0; i < n; i++) {
            if(visible[i]) continue;
            r++;
            // Illuminate lights[i+1] -> 3 more visible
            i += 2;
        }
        return r;
    }
}