/**
 */
package fr.se301b.taskset;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Connection</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.se301b.taskset.Connection#getQueueSize <em>Queue Size</em>}</li>
 *   <li>{@link fr.se301b.taskset.Connection#getSourcePort <em>Source Port</em>}</li>
 *   <li>{@link fr.se301b.taskset.Connection#getDestPort <em>Dest Port</em>}</li>
 *   <li>{@link fr.se301b.taskset.Connection#getTaskSet <em>Task Set</em>}</li>
 * </ul>
 *
 * @see fr.se301b.taskset.TasksetPackage#getConnection()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='PortTypesMatch SourceIsOutput DestIsInput PositiveQueueSize'"
 * @generated
 */
public interface Connection extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Queue Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Queue Size</em>' attribute.
	 * @see #setQueueSize(int)
	 * @see fr.se301b.taskset.TasksetPackage#getConnection_QueueSize()
	 * @model
	 * @generated
	 */
	int getQueueSize();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Connection#getQueueSize <em>Queue Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Queue Size</em>' attribute.
	 * @see #getQueueSize()
	 * @generated
	 */
	void setQueueSize(int value);

	/**
	 * Returns the value of the '<em><b>Source Port</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Port#getOutgoingConnections <em>Outgoing Connections</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source Port</em>' reference.
	 * @see #setSourcePort(Port)
	 * @see fr.se301b.taskset.TasksetPackage#getConnection_SourcePort()
	 * @see fr.se301b.taskset.Port#getOutgoingConnections
	 * @model opposite="outgoingConnections" required="true"
	 * @generated
	 */
	Port getSourcePort();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Connection#getSourcePort <em>Source Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source Port</em>' reference.
	 * @see #getSourcePort()
	 * @generated
	 */
	void setSourcePort(Port value);

	/**
	 * Returns the value of the '<em><b>Dest Port</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Port#getIncomingConnections <em>Incoming Connections</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Dest Port</em>' reference.
	 * @see #setDestPort(Port)
	 * @see fr.se301b.taskset.TasksetPackage#getConnection_DestPort()
	 * @see fr.se301b.taskset.Port#getIncomingConnections
	 * @model opposite="incomingConnections" required="true"
	 * @generated
	 */
	Port getDestPort();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Connection#getDestPort <em>Dest Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Dest Port</em>' reference.
	 * @see #getDestPort()
	 * @generated
	 */
	void setDestPort(Port value);

	/**
	 * Returns the value of the '<em><b>Task Set</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.TaskSet#getOwnedConnections <em>Owned Connections</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Task Set</em>' container reference.
	 * @see #setTaskSet(TaskSet)
	 * @see fr.se301b.taskset.TasksetPackage#getConnection_TaskSet()
	 * @see fr.se301b.taskset.TaskSet#getOwnedConnections
	 * @model opposite="ownedConnections" transient="false"
	 * @generated
	 */
	TaskSet getTaskSet();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Connection#getTaskSet <em>Task Set</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Task Set</em>' container reference.
	 * @see #getTaskSet()
	 * @generated
	 */
	void setTaskSet(TaskSet value);

} // Connection
