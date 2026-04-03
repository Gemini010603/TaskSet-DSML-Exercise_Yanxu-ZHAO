/**
 */
package fr.se301b.taskset;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Port</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.se301b.taskset.Port#getDirection <em>Direction</em>}</li>
 *   <li>{@link fr.se301b.taskset.Port#getDataType <em>Data Type</em>}</li>
 *   <li>{@link fr.se301b.taskset.Port#getTask <em>Task</em>}</li>
 *   <li>{@link fr.se301b.taskset.Port#getOutgoingConnections <em>Outgoing Connections</em>}</li>
 *   <li>{@link fr.se301b.taskset.Port#getIncomingConnections <em>Incoming Connections</em>}</li>
 * </ul>
 *
 * @see fr.se301b.taskset.TasksetPackage#getPort()
 * @model
 * @generated
 */
public interface Port extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Direction</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.se301b.taskset.PortDirection}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Direction</em>' attribute.
	 * @see fr.se301b.taskset.PortDirection
	 * @see #setDirection(PortDirection)
	 * @see fr.se301b.taskset.TasksetPackage#getPort_Direction()
	 * @model
	 * @generated
	 */
	PortDirection getDirection();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Port#getDirection <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Direction</em>' attribute.
	 * @see fr.se301b.taskset.PortDirection
	 * @see #getDirection()
	 * @generated
	 */
	void setDirection(PortDirection value);

	/**
	 * Returns the value of the '<em><b>Data Type</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.se301b.taskset.DataType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Data Type</em>' attribute.
	 * @see fr.se301b.taskset.DataType
	 * @see #setDataType(DataType)
	 * @see fr.se301b.taskset.TasksetPackage#getPort_DataType()
	 * @model
	 * @generated
	 */
	DataType getDataType();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Port#getDataType <em>Data Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Data Type</em>' attribute.
	 * @see fr.se301b.taskset.DataType
	 * @see #getDataType()
	 * @generated
	 */
	void setDataType(DataType value);

	/**
	 * Returns the value of the '<em><b>Task</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Task#getOwnedPorts <em>Owned Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Task</em>' container reference.
	 * @see #setTask(Task)
	 * @see fr.se301b.taskset.TasksetPackage#getPort_Task()
	 * @see fr.se301b.taskset.Task#getOwnedPorts
	 * @model opposite="ownedPorts" transient="false"
	 * @generated
	 */
	Task getTask();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Port#getTask <em>Task</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Task</em>' container reference.
	 * @see #getTask()
	 * @generated
	 */
	void setTask(Task value);

	/**
	 * Returns the value of the '<em><b>Outgoing Connections</b></em>' reference list.
	 * The list contents are of type {@link fr.se301b.taskset.Connection}.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Connection#getSourcePort <em>Source Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Outgoing Connections</em>' reference list.
	 * @see fr.se301b.taskset.TasksetPackage#getPort_OutgoingConnections()
	 * @see fr.se301b.taskset.Connection#getSourcePort
	 * @model opposite="sourcePort"
	 * @generated
	 */
	EList<Connection> getOutgoingConnections();

	/**
	 * Returns the value of the '<em><b>Incoming Connections</b></em>' reference list.
	 * The list contents are of type {@link fr.se301b.taskset.Connection}.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Connection#getDestPort <em>Dest Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Incoming Connections</em>' reference list.
	 * @see fr.se301b.taskset.TasksetPackage#getPort_IncomingConnections()
	 * @see fr.se301b.taskset.Connection#getDestPort
	 * @model opposite="destPort"
	 * @generated
	 */
	EList<Connection> getIncomingConnections();

} // Port
