import java.util.Scanner;

class NodoArbol{
	
	private NodoArbol nodoIzquierdo;
	private int dato; 
	private NodoArbol nodoDerecho;
	
	//1) Crear 
	public NodoArbol(int dato) {
		nodoIzquierdo = null; // no es necesario, Java lo realiza
		this.dato = dato;
		nodoDerecho = null; // no es necesario, java lo realiza
	}

	public NodoArbol getNodoIzquierdo() {
		return nodoIzquierdo;
	}

	public void setNodoIzquierdo(NodoArbol nodoIzquierdo) {
		this.nodoIzquierdo = nodoIzquierdo;
	}

	public int getDato() {
		return dato;
	}

	public void setDato(int dato) {
		this.dato = dato;
	}

	public NodoArbol getNodoDerecho() {
		return nodoDerecho;
	}

	public void setNodoDerecho(NodoArbol nodoDerecho) {
		this.nodoDerecho = nodoDerecho;
	}

	@Override
	public String toString() {
		return "NodoArbol [nodoIzquierdo=" + nodoIzquierdo + ", dato=" + dato + ", nodoDerecho=" + nodoDerecho + "]";
	}
}

/*
 * OPERACIONES PARA EL ABB - Arbol Binario de Busqueda (BST por sus siglas en ingles)
 * 
 * 	1) Crear
 * 	2) Insertar
 * 	3) Buscar/Mostrar
 * 	4) Eliminar
 */

class ArbolBinarioBusqueda{
	
	NodoArbol raiz;

	
	//1) Crear
	public ArbolBinarioBusqueda() {
		raiz = null;
	}

	//2)Agregar
	public void agregarNodo(int dato) {
	    
	    NodoArbol nuevoNodo = new NodoArbol(dato);
	    
	   
	    if(raiz == null) {
	        raiz = nuevoNodo;
	        
	    }else { 
	        
	        NodoArbol nodoPadre = raiz;
	        NodoArbol nodoActual = raiz;
	        
	        while(nodoActual != null) {
	            nodoPadre = nodoActual;
	            
	            if(dato <= nodoActual.getDato()) { //movimiento a la izquierda
	                
	                nodoActual = nodoActual.getNodoIzquierdo();
	                if(nodoActual == null) {
	                    nodoPadre.setNodoIzquierdo(nuevoNodo);
	                    return;
	                }
	                
	            }else { //movimiento a la derecha
	            
	                nodoActual = nodoActual.getNodoDerecho();
	                if(nodoActual == null) {
	                    nodoPadre.setNodoDerecho(nuevoNodo);
	                    return;
	                }
	            }
	        }
	    }
	}//metodo agregar nodo
	
	
	public void recorrerPostorden() {
		System.out.println("Recorrido en post orden");
		postOrdenRecurisvo(raiz);
		System.out.println();
		
	}
	
	
	public void postOrdenRecurisvo(NodoArbol nodo) {
		
		if(nodo!=null) {
			
			postOrdenRecurisvo(nodo.getNodoIzquierdo());
			
			postOrdenRecurisvo(nodo.getNodoDerecho());
			
			System.out.println(nodo.getDato() + " ");
			
			
		}
		
	}
	
	
	public void recorrerArbolInorden() {
		System.out.println("Recorrido en inorden");
		inordenRecursivo(raiz);
		System.out.println();
	}
	
	public void inordenRecursivo(NodoArbol nodo) {
		if(nodo!=null) {
			inordenRecursivo(nodo.getNodoIzquierdo());
			
			System.out.println(nodo.getDato());
			
			inordenRecursivo(nodo.getNodoDerecho());
			
			
		}
	}
	

	public void recorridoArbolPreorden() {
		System.err.println("Recorrido en preorden ");
		
	}
	
	public void preordenRecursivo(NodoArbol nodo) {
		if(nodo!=null) {
			
			System.out.println(nodo.getDato());
			
			preordenRecursivo(nodo.getNodoIzquierdo());
			
			preordenRecursivo(nodo.getNodoDerecho());
			
		}
		
		
	}
	
	
	
	public void encontrarMayor() {
	if(raiz==null) {
		System.out.println("El arbol esta vacio");
		return;
	}
	
	
	NodoArbol actualMenor = raiz;
	
	while(actualMenor.getNodoIzquierdo()!=null) {
		actualMenor=actualMenor.getNodoIzquierdo();
		
	}
	
	NodoArbol actual = raiz;
	
	while(actual.getNodoDerecho()!=null) {
		actual=actual.getNodoDerecho();
		
	}
	System.out.println("Dato mayor" + actual.getDato());
	System.out.println("Dato menor" +actualMenor.getDato());
	
}
	

	public boolean buscar(int dato) {
		if(raiz ==null) {
			return false;
		}
		
		NodoArbol actual = raiz;
		
		while(actual !=null) {
			if(dato ==actual.getDato()) {
				return true;
			}else if(dato <actual.getDato()) {
				actual = actual.getNodoIzquierdo();
				
			}else {
				actual = actual.getNodoDerecho();
				
			}
			
			
		}
		
		return false;
	}
	
	public boolean buscarRecursivo(int dato) {
		return buscarRecursivo(raiz, dato);
		
	}
	
	public boolean buscarRecursivo(NodoArbol nodo, int dato) {
		
		if(nodo==null) {
			return false;
		}
		if(dato==nodo.getDato()) {
			return true;
		}else if(dato<nodo.getDato()) {
			return buscarRecursivo(nodo.getNodoIzquierdo(),dato);
			
		}else {
			return buscarRecursivo(nodo.getNodoDerecho(),dato);
			
		}
		
	}
	
	
	public void mostrarBusqueda(int dato) {
		boolean encontrado =buscar(dato);
		
		
		if(encontrado) {
			System.out.println("El dato ha sido encontrado"+dato);
		}else {
			System.out.println("El dato no ha sido encontrado"+dato);
		}	
	}
	
	
	
	
	public NodoArbol buscarNodo(int dato) {
		if(raiz ==null) {
			return null;
		}
		
		NodoArbol actual = raiz;
		
		while(actual!=null) {
			if(dato==actual.getDato()) {
				return actual;
			}else if(dato <actual.getDato()) {
				actual = actual.getNodoIzquierdo();
				
			}else{
				actual = actual.getNodoDerecho();
			}
		}
		
		return null;
	}
	
	/*public void buscarConPasos(int dato) {
		if (raiz ==null) {
			System.out.println("El arbol esta vacio");
			return;
			
		}
		System.out.println("Buscando:"+dato);
		
		NodoArbol actual = raiz;
		
		int pasos=0;
		
		while(actual !=null) {
		pasos++;
		System.out.println();
		
		
		
	}
	*/
	
	public boolean eliminar(int dato) {
        if (raiz == null) {
            System.out.println("El árbol está vacío");
            return false;
        }
        
       
        if (raiz.getDato() == dato) {
            raiz = eliminarNodo(raiz);
            return true;
        }
        
        
        NodoArbol padre = null;
        NodoArbol actual = raiz;
        boolean esHijoIzquierdo = false;
        
       
        while (actual != null && actual.getDato() != dato) {
            padre = actual;
            
            if (dato < actual.getDato()) {
                actual = actual.getNodoIzquierdo();
                esHijoIzquierdo = true;
            } else {
                actual = actual.getNodoDerecho();
                esHijoIzquierdo = false;
            }
        }
        
       
        if (actual == null) {
            System.out.println("El dato " + dato + " no existe en el árbol");
            return false;
        }
        
        
        NodoArbol nuevoHijo = eliminarNodo(actual);
        
       
        if (esHijoIzquierdo) {
            padre.setNodoIzquierdo(nuevoHijo);
        } else {
            padre.setNodoDerecho(nuevoHijo);
        }
        
        System.out.println("Dato " + dato + " eliminado correctamente");
        return true;
    }
    
   
    private NodoArbol eliminarNodo(NodoArbol nodo) {
       
        if (nodo.getNodoIzquierdo() == null && nodo.getNodoDerecho() == null) {
            System.out.println("  - Caso 1: Nodo hoja eliminado");
            return null;
        }
        
       
        if (nodo.getNodoIzquierdo() == null) {
            System.out.println("  - Caso 2: Nodo con solo hijo derecho");
            return nodo.getNodoDerecho();
        }
       
        if (nodo.getNodoDerecho() == null) {
            System.out.println("  - Caso 2: Nodo con solo hijo izquierdo");
            return nodo.getNodoIzquierdo();
        }
        
        
        System.out.println("  - Caso 3: Nodo con dos hijos");
        
        
        NodoArbol sucesor = encontrarMinimo(nodo.getNodoDerecho());
        System.out.println("  - Sucesor encontrado: " + sucesor.getDato());
        
        
        nodo.setDato(sucesor.getDato());
        
       
        nodo.setNodoDerecho(eliminarMinimo(nodo.getNodoDerecho()));
        
        return nodo;
    }
    
  
    private NodoArbol encontrarMinimo(NodoArbol nodo) {
        while (nodo.getNodoIzquierdo() != null) {
            nodo = nodo.getNodoIzquierdo();
        }
        return nodo;
    }
    
    
    private NodoArbol eliminarMinimo(NodoArbol nodo) {
        if (nodo.getNodoIzquierdo() == null) {
            return nodo.getNodoDerecho();
        }
        nodo.setNodoIzquierdo(eliminarMinimo(nodo.getNodoIzquierdo()));
        return nodo;
    }

	
	
	
	
	
}//class

public class PruebaArbolBinarioBusqueda {

	public static void main(String[] args) {
		
		
		        Scanner scanner = new Scanner(System.in);
		        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
		        int opcion, dato;
		        boolean salir = false;
		        
		        System.out.println("=== ARBOL BINARIO DE BUSQUEDA ===");
		        
		        while (!salir) {
		           
		            System.out.println("\n=== MENU PRINCIPAL ===");
		            System.out.println("1. Agregar nodo");
		            System.out.println("2. Recorrer Inorden");
		            System.out.println("3. Recorrer Preorden");
		            System.out.println("4. Recorrer Postorden");
		            System.out.println("5. Buscar dato");
		            System.out.println("6. Mostrar mayor y menor");
		            System.out.println("7. Eliminar nodo");
		            System.out.println("8. Salir");
		            System.out.println("======================");
		            System.out.print("Seleccione una opcion: ");
		            opcion = scanner.nextInt();
		            
		            if (opcion == 1) {
		                
		                System.out.print("Ingrese el dato a agregar: ");
		                dato = scanner.nextInt();
		                arbol.agregarNodo(dato);
		                System.out.println("Dato " + dato + " agregado correctamente");
		                
		            } else if (opcion == 2) {
		               
		                arbol.recorrerArbolInorden();
		                
		            } else if (opcion == 3) {
		                
		                System.out.println("Recorrido en preorden:");
		                arbol.preordenRecursivo(arbol.raiz);
		                System.out.println();
		                
		            } else if (opcion == 4) {
		               
		                arbol.recorrerPostorden();
		                
		            } else if (opcion == 5) {
		                
		                System.out.print("Ingrese el dato a buscar: ");
		                dato = scanner.nextInt();
		                arbol.mostrarBusqueda(dato);
		                
		            } else if (opcion == 6) {
		                
		                arbol.encontrarMayor();
		                
		            } else if (opcion == 7) {
		                
		                System.out.print("Ingrese el dato a eliminar: ");
		                dato = scanner.nextInt();
		                arbol.eliminar(dato);
		                
		            } else if (opcion == 8) {
		                
		                System.out.println("¡Hasta luego!");
		                salir = true;
		                
		            } else {
		                System.out.println("Opcion invalida. Intente nuevamente.");
		            }
		            
		           
		            if (!salir) {
		                System.out.println("\nPresione Enter para continuar...");
		                scanner.nextLine();
		                scanner.nextLine();
		            }
		        }
		        
	 }
}