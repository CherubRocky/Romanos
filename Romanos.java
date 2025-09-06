public class Romanos {

    public int[] separar(String s) {
	int[] posiciones = new int[7];
	boolean finM, finD, finC, finL, finX, finV;
	finM = finD = finC = finL = finX = finV = false;
	for (int i = 0; i < s.length(); i++) {
	    if (s.charAt(i) == 'M') {
		if (finM) {
		    posiciones[1]++;
		    posiciones[2] += 3;
		}
		else {
		    posiciones[0]++;
		}
	    }
	    else if (s.charAt(i) == 'D') {
		if (finD) {
		    posiciones[2] += 3;
		}
		else {
		    finM = true;
		    posiciones[1]++;
		}
	    }
	    else if (s.charAt(i) == 'C') {
		if (finC) {
		    posiciones[3]++;
		    posiciones[4] += 3;
		}
		else {
		    finM = true;
		    finD = true;
		    posiciones[2]++;
		}
	    }
	    else if (s.charAt(i) == 'L') {
		if (finL) {
		    posiciones[4] += 3;
		}
		else {
		    finC = true;
		    posiciones[3]++;
		}
	    }
	    else if (s.charAt(i) == 'X') {
		if (finX) {
		    posiciones[5]++;
		    posiciones[6] += 3;
		}
		else {
		    finC = true;
		    finL = true;
		    posiciones[4]++;
		}
	    }
	    else if (s.charAt(i) == 'V') {
		if (finV) {
		    posiciones[6] += 3;
		}
		else {
		    finX = true;
		    posiciones[5]++;
		}
	    }
	    else if (s.charAt(i) == 'I') {
		finX = true;
		finV = true;
		posiciones[6]++;
	    }
	}
	return posiciones.clone();
    }

    public int[] multiplicar(int[] a, int[] b) {
	int[] c = new int[7];
	int[] valores = {1000, 500, 100, 50, 10, 5, 1};
	for (int i = b.length - 1; i >= 0; i--) {
	    for (int j = b.length - 1; j >= 0; j--) {
		if (b[i] != 0)
		    c[j] += a[j] * b[i] * valores[i];
	    }
	}
	return c;
    }

    public int[] ajusta(int[] a) {
	int residuo = a[6] % 5;
	a[5] += a[6] / 5;
	a[6] = residuo;
	a[4] += a[5] / 2;
	a[5] = a[5] % 2;
	a[3] += a[4] / 5;
	a[4] = a[4] % 5;
	a[2] += a[3] / 2;
	a[3] = a[3] % 2;
	a[1] += a[2] / 5;
	a[2] = a[2] % 5;
	a[0] += a[1] / 2;
	a[1] = a[1] % 2;
	return a;
    }

    public String parse(int[] a) {
	StringBuilder sb = new StringBuilder();
	char[] sim = {'M', 'D', 'C', 'L', 'X', 'V', 'I'};
	for (int i = 0; i < a.length; i++) {
	    if (i == 1 && a[1] == 1 && a[2] == 4) {
		sb.append("CM");
		a[1] = 0;
		a[2] = 0;
	    }
	    if (i == 2 && a[2] == 4) {
		sb.append("CD");
		a[2] = 0;
	    }
	    if (i == 3 && a[3] == 1 && a[4] == 4) {
		sb.append("XC");
		a[3] = 0;
		a[4] = 0;
	    }
	    if (i == 4 && a[4] == 4) {
		sb.append("XL");
		a[4] = 0;
	    }
	    if (i == 5 && a[5] == 1 && a[6] == 4) {
		sb.append("IX");
		a[5] = 0;
		a[6] = 0;
	    }
	    if (i == 6 && a[6] == 4) {
		sb.append("IV");
		a[6] = 0;
	    }
	    for (int j = 0; j < a[i]; j++ )
		sb.append(sim[i]);
	}
	return sb.toString();
    }

    public void opera(String s1, String s2) {
	int[] a = separar(s1);
	int[] b = separar(s2);
	int[] c = multiplicar(a, b);
	ajusta(c);
	System.out.println(parse(c));
    }

    
}
